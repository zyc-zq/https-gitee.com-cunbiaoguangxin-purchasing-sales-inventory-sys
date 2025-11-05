package com.zeroone.star.storemanagement.service.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j2.store.*;
import com.zeroone.star.project.query.j2.store.OtherOutQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.storemanagement.convertor.ExtryConverter;
import com.zeroone.star.storemanagement.convertor.MsExtryMapper;
import com.zeroone.star.storemanagement.entity.*;
import com.zeroone.star.storemanagement.mapper.*;
import com.zeroone.star.storemanagement.service.IOtherOutService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
public class OtherOutServiceImpl extends ServiceImpl<OtherOutMapper, ExtryDO> implements IOtherOutService {

    @Resource
    private OtherOutMapper otherOutMapper;
    @Resource
    private OtherOutInfoMapper otherOutInfoMapper;
    @Resource
    private GoodsMapper goodsMapper;
    @Resource
    private RoomMapper roomMapper;
    @Resource
    private CostMapper costMapper;
    @Resource
    private BatchMapper batchMapper;
    @Resource
    ExtryConverter extryConverter;
    @Autowired
    MsExtryMapper ms;
    private final Snowflake snowflake = IdUtil.getSnowflake();
    @Override
    public void examine(List<Integer> ids) {
        //1.取出出库单ID
        Integer extryId = ids.get(0);
        QueryWrapper<ExtryDO> extryDOQueryWrapper = new QueryWrapper<>();
        extryDOQueryWrapper.eq("examine", 1).eq("id", extryId);
        ExtryDO extryDO = otherOutMapper.selectById(extryDOQueryWrapper);
        //2.执行反审核，无需验证库存批次，直接修改审核状态
        if(extryDO.getExamine() == 1){
            update().set("examine",0).eq("id", ids.get(0)).update();
            return;
        }
        //3.执行审核
        //4.根据Id查询该出库单每一个商品的类型，常规商品需要查询库存
        QueryWrapper<ExtryInfoDO> extryInfoDOQueryWrapper = new QueryWrapper<>();
        extryInfoDOQueryWrapper.eq("pid", extryId);
        List<ExtryInfoDO> extryInfoDOList = otherOutInfoMapper.selectList(extryInfoDOQueryWrapper);
        if(extryInfoDOList == null || extryInfoDOList.isEmpty()) {
            throw new RuntimeException("出库单信息有误!");
        }
        for (ExtryInfoDO extryInfoDO : extryInfoDOList) {
            String goodsId = extryInfoDO.getGoods();
            QueryWrapper<GoodsDO> goodsQueryWrapper = new QueryWrapper<>();
            goodsQueryWrapper.select("type").eq("id", goodsId);
            GoodsDO goodsDO = goodsMapper.selectOne(goodsQueryWrapper);
            if(goodsDO.getType() == 0) {
                //常规商品查询库存
                String warehouse = extryInfoDO.getWarehouse();
                QueryWrapper<RoomDO> roomDOQueryWrapper = new QueryWrapper<>();
                List<RoomDO> roomDOS = roomMapper.selectList(
                        roomDOQueryWrapper
                                .select("goods", "nums")
                                .eq("warehouse", warehouse)
                                .eq("goods", goodsId)
                );
                if(roomDOS == null){
                    throw new RuntimeException("仓储信息不存在!");
                }
                //初始化库存
                BigDecimal stock = BigDecimal.ZERO;
                //获取该仓库中所有该类型商品的库存
                for (RoomDO roomDO : roomDOS) {
                    stock = stock.add(roomDO.getNums());
                }
                if(stock.compareTo(extryInfoDO.getNums()) < 0) {
                    throw new RuntimeException("库存不足!");
                }
                //5.检查该出库单商品是否满足批次要求，如满足批次要求，则继续审核批次
                if(extryInfoDO.getBatch() != null && !extryInfoDO.getBatch().isEmpty()){
                    QueryWrapper<BatchDO> batchDOQueryWrapper = new QueryWrapper<>();
                    batchDOQueryWrapper.eq("warehouse", extryInfoDO.getWarehouse()).eq("number", extryInfoDO.getBatch());
                    BatchDO batchDO = batchMapper.selectOne(batchDOQueryWrapper);
                    if(batchDO == null) {
                        throw new RuntimeException("批次信息有误!");
                    }
                    boolean batchMatch = extryInfoDO.getBatch().equals(batchDO.getNumber()) &&
                            Objects.equals(extryInfoDO.getMfd(), batchDO.getTime()) &&
                            batchDO.getWarehouse().equals(extryInfoDO.getWarehouse()) &&
                            Objects.equals(extryInfoDO.getNums(), batchDO.getNums());

                    if (!batchMatch) {
                        throw new RuntimeException("批次信息不匹配!");
                    }
                }
            }
        }
        update().set("examine", 1).eq("id", ids.get(0)).update();
    }

    @Override
    public void check(List<Integer> ids) {
        ExtryDO extryDO = otherOutMapper.selectById(ids.get(0));
        if(extryDO != null) {
            update().set("`check`", extryDO.getCheck() == 1 ? 0 : 1).eq("id", ids.get(0)).update();
        }
    }

    @Override
    public byte[] exportOrderList(List<String> ids) {
        // 判断传入ID列表是否为空
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("导出数据ID列表不能为空");
        }
        List<ExtryDO> dataList = otherOutMapper.selectMainIds(ids);

        // 判断查询结果是否为空
        if (dataList == null || dataList.isEmpty()) {
            throw new RuntimeException("未查询到相关数据");
        }
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            EasyExcel.write(outputStream, ExtryDO.class)
                    .sheet("其他出库单")
                    .doWrite(dataList);
            byte[] result = outputStream.toByteArray();
            log.info("生成Excel文件大小: {} 字节", result.length);
            return result;
        } catch (IOException e) {
            throw new RuntimeException("导出Excel失败", e);
        }
    }


    @Override
    public byte[] exportOrderDetails(List<String> ids) {
        // 判断传入ID列表是否为空
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("导出数据ID列表不能为空");
        }
        List<ExtryInfoDO> detailList = otherOutInfoMapper.selectByMainIds(ids);
        // 判断查询结果是否为空
        if (detailList == null || detailList.isEmpty()) {
            throw new RuntimeException("未查询到相关明细数据");
        }
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            EasyExcel.write(outputStream, ExtryInfoDO.class)
                    .sheet("其他出库单明细")
                    .doWrite(detailList);

            return outputStream.toByteArray();

        } catch (IOException e) {
            throw new RuntimeException("导出Excel失败", e);
        }
    }

    @Override
    @Transactional
    public void importOrders(InputStream inputStream) throws Exception {
        List<ExtryDO> dataList = EasyExcel.read(inputStream)
                .head(ExtryDO.class)
                .sheet()
                .doReadSync();

        for (ExtryDO dto : dataList) {
            // 转换并保存入库
            ExtryDO entity = convertToEntity(dto);
            otherOutMapper.insert(entity);
        }
    }

    @Override
    public JsonVO<String> addOtherOutList(OtherOutListDTO dto) {
        if (!checkPermission()) {
            return JsonVO.fail("用户无操作权限");
        }
        // 更新出库单
        ExtryDO extryDO = convertToExtryDO(dto);
        otherOutMapper.insert(extryDO);

        String extryId = extryDO.getId();
        System.out.println("生成的主表ID: " + extryId);

        // 检查是否有详情数据
        if (dto.getOtherOutListInfoDTOList() == null || dto.getOtherOutListInfoDTOList().isEmpty()) {
            return JsonVO.fail("出库单详情不能为空");
        }

        // 遍历所有详情项并插入
        for (OtherOutListInfoDTO detail : dto.getOtherOutListInfoDTOList()) {
            ExtryInfoDO extryInfoDO = ms.addDetailDtoToExtryInfo(detail); // 使用详情DTO转换
            extryInfoDO.setId(String.valueOf(snowflake.nextId()%100000000));
            extryInfoDO.setPid(extryId);

            // 调试输出
            System.out.println("插入详情: goods=" + extryInfoDO.getGoods() +
                    ", nums=" + extryInfoDO.getNums() +
                    ", price=" + extryInfoDO.getPrice());

            otherOutInfoMapper.insertByOne(extryInfoDO);
        }

        logOperation(String.valueOf(extryDO.getId()), "新增入库单");
        return JsonVO.success("添加成功");
    }

    @Override
    public JsonVO<OtherOutListInfoDTO> getOtherOutListInfo(String id) {
        // 1.检查用户权限 权限校验可以定义AOP切面实现
        if (!checkPermission()) {
            log.info("用户无操作权限");
        }
        // 2.判断入库单是否存在
        ExtryDO exist = otherOutMapper.selectById(id);
        if (exist == null) {
            log.info("出库单不存在");
        }
        ExtryInfoDO extryInfoDO = otherOutInfoMapper.selectById(id);
        // 3.查询入库单详细
        OtherOutListInfoDTO dto = ms.extryInfoToOtherOutListInfoDTO(extryInfoDO);
        // 4.记录操作日志
        logOperation(dto.getId(), "查询出库单详细");
        return JsonVO.success(dto);
    }

    @Override
    public JsonVO<PageDTO<OtherOutListDTO>> listOtherOut(OtherOutQuery query) {
        // 创建分页对象
        Page<ExtryDO> doPage = new Page<>(query.getPageIndex(), query.getPageSize());

        // 调用mapper进行分页查询
        Page<ExtryDO> doResult = otherOutMapper.selectOtherOutListPage(doPage, query);
        // 使用MapStruct 转换器进行批量转换
        List<OtherOutListDTO> dtoList = extryConverter.toDTOList(doResult.getRecords());
        // 构建返回的分页数据对象
        PageDTO<OtherOutListDTO> pageDTO = new PageDTO<>();
        pageDTO.setPageSize(doResult.getSize());
        pageDTO.setTotal(doResult.getTotal());
        pageDTO.setRows(dtoList);
        log.info("查询其他入库单列表成功, 共{}条记录", doResult.getTotal());
        return JsonVO.success(pageDTO);
    }

    private ExtryDO convertToEntity(ExtryDO dto) {
        ExtryDO entity = new ExtryDO();
        entity.setId(dto.getId());
        entity.setCustomer(dto.getCustomer());
        entity.setFrame(dto.getFrame());
        entity.setTime(dto.getTime());
        entity.setNumber(dto.getNumber());
        entity.setType(dto.getType());
        entity.setTotal(dto.getTotal());
        entity.setCost(dto.getCost());
        entity.setPeople(dto.getPeople());
        entity.setLogistics(dto.getLogistics());
        entity.setFile(dto.getFile());
        entity.setData(dto.getData());
        entity.setMore(dto.getMore());
        entity.setExamine(dto.getExamine());
        entity.setCse(dto.getCse());
        entity.setCheck(dto.getCheck());
        entity.setUser(dto.getUser());
        return entity;
    }
    private ExtryDO convertToExtryDO(OtherOutListDTO dto) {
        ExtryDO entity = new ExtryDO();
        entity.setId(dto.getId());
        entity.setCustomer(dto.getCustomer());
        entity.setFrame(dto.getFrame());
        entity.setTime(dto.getTime());
        entity.setNumber(dto.getNumber());
        entity.setType(dto.getType());
        entity.setTotal(dto.getTotal());
        entity.setCost(dto.getCost());
        entity.setPeople(dto.getPeople());
        entity.setLogistics(dto.getLogistics());
        entity.setFile(dto.getFile());
        entity.setData(dto.getData());
        entity.setMore(dto.getMore());
        entity.setExamine(dto.getExamine());
        entity.setCse(dto.getCse());
        entity.setCheck(dto.getCheck());
        entity.setUser(dto.getUser());
        return entity;
    }
    private boolean checkPermission() {
        return true;
    }
    /**
     * 记录操作日志
     */
    private void logOperation(String transferId, String operation) {
        // TODO: 实现操作日志记录
        log.info("操作日志：入库单ID: {}, 操作: {}", transferId, operation);
    }


}



