package com.zeroone.star.purchase.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnDetailReportDTO;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.user.UserDTO;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnAddDTO;
import com.zeroone.star.project.query.j3.purchase.PurchaseReturnQuery;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnDetailVO;
import com.zeroone.star.project.vo.j3.purchase.PurchaseReturnListVO;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.CheckOutReturnGoodsDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;

import com.zeroone.star.purchase.DO.BreDO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.IBreBillService;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.zeroone.star.purchase.service.IBreService;


import com.zeroone.star.purchase.utils.PurchaseExcelExportDetailUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.*;

import com.zeroone.star.purchase.service.IGoodsService;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import lombok.RequiredArgsConstructor;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {
    private final BreMapper breMapper;

    @Resource
    private PurchaseExcelExportDetailUtil exportDetailUtil;


    /**
     * 批量导出采购退货单详细报表
     * @param ids 采购退货单id列表
     * @return 响应实体
     * @author 简单点
     * @since 2025/10/27
     */
    @Override
    public ResponseEntity<byte[]> exportBreInfo(List<String> ids) {
        // 1. 检查采购退货单id列表是否为空
        if (ids == null || ids.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        // 2. 封装查询结果
        List<PurchaseReturnDetailReportDTO> reportDTOList = breMapper.exportBreInfo(ids);
        // 3. 判断查询结果是否为空
        if (reportDTOList == null || reportDTOList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        log.info("查询到 {} 条记录", reportDTOList.size());
        try {
            // 4. 创建ZIP文件
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ZipOutputStream zos = new ZipOutputStream(baos);
            // 5. 按单据分组（同一个单据编号可能有多个商品）
            Map<String, List<PurchaseReturnDetailReportDTO>> groupedByNumber = reportDTOList.stream()
                    .collect(Collectors.groupingBy(dto ->
                            dto.getNumber() != null ? dto.getNumber() : "unknown"));
            // 6. 为每个单据创建Excel文件
            for (Map.Entry<String, List<PurchaseReturnDetailReportDTO>> entry : groupedByNumber.entrySet()) {
                String number = entry.getKey();
                List<PurchaseReturnDetailReportDTO> items = entry.getValue();
                if (!items.isEmpty()) {
                    PurchaseReturnDetailReportDTO firstItem = items.get(0);
                    String fileName = String.format("采购退货单_%s_%s.xlsx",
                            getSafeString(firstItem.getSupplier()),
                            number);
                    // 使用EasyExcel生成Excel文件
                    byte[] excelBytes = exportDetailUtil.createExcelForBre(
                            firstItem,
                            getSafeString(firstItem.getSupplier()),
                            getSafeString(firstItem.getTime()),
                            number
                    );
                    // 将Excel文件写入ZIP
                    ZipEntry zipEntry = new ZipEntry(fileName);
                    zos.putNextEntry(zipEntry);
                    zos.write(excelBytes);
                    zos.closeEntry();
                    log.info("生成Excel文件: {}", fileName);
                }
            }
            zos.finish();
            zos.close();
            // 7. 构建响应
            byte[] zipBytes = baos.toByteArray();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            String timestamp = String.valueOf(System.currentTimeMillis());
            String originalFileName = "采购退货单详细报表_" + timestamp + ".zip";
            String zipFileName = URLEncoder.encode(originalFileName, StandardCharsets.UTF_8.toString());
            headers.setContentDispositionFormData("attachment", zipFileName);
            headers.setContentLength(zipBytes.length);
            log.info("ZIP文件生成成功，大小: {} bytes", zipBytes.length);
            return new ResponseEntity<>(zipBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            log.error("导出Excel失败", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(("导出失败: " + e.getMessage()).getBytes());
        }

    }


    /**
     * 获取安全的字符串
     * @param value 待处理的字符串
     * @return 安全的字符串
     * @author 简单点
     * @since 2025/10/27
     */
    private String getSafeString(String value) {
        return value == null ? "" : value;
    }

    /**
     * @author xiaoliu
     * 注入IGoodsService
     */
    @Resource
    private IGoodsService iGoodsService;

    /**
     * @author xiaoliu
     * 注入IGoodsService
     */

    @Lazy
    @Resource
    private IBreInfoService iBreInfoService;

    /**
     * @author xiaoliu
     * 注入IGoodsService
     */
    @Resource
    private IBreBillService iBreBillService;

    @Resource
    UserHolder userHolder;

    /**
     * @author xiaoliu
     * 获取获取采购退货单列表VO
     * @param purchaseReturnQuery
     * @return
     */
    @Override
    public PageDTO<PurchaseReturnListVO> getPurchaseReturnPageDATO(PurchaseReturnQuery purchaseReturnQuery) {
        // 1.查询主表bre：获取BreDO列表
        // 1.1获取查询构造器
        QueryWrapper<BreDO> queryWrapper = this.getQueryWrapper(purchaseReturnQuery);
        // 1.2查询数据
        List<BreDO> breDOList = this.list(queryWrapper);

        // 2.查询核销金额 并风封装VO：bre_bill
        List<PurchaseReturnListVO> purchaseReturnListVOList = iBreBillService.getBreVOList(breDOList);

        // 3.封装为MP的Page对象
        long pageIndex = purchaseReturnQuery.getPageIndex();
        long pageSize = purchaseReturnQuery.getPageSize();
        Page<PurchaseReturnListVO> breVOPage = new Page<>(pageIndex, pageSize);
        breVOPage.setRecords(purchaseReturnListVOList);

        // 4.Page转PageDTO并返回数据
        return PageDTO.create(breVOPage);
    }

    /**
     * @author xiaoliu
     * 新增采购退货单
     * @param purchaseReturnAddDTO
     * @return
     */
    @Override
    @Transactional  //涉及多表操作，开始事务
    public String addPurchaseReturn(PurchaseReturnAddDTO purchaseReturnAddDTO) {
        // 1.保存主表
        BreDO breDO = new BreDO();
        BeanUtils.copyProperties(purchaseReturnAddDTO, breDO);
        // 1.2设置默认业务字段
        breDO.setExamine(0);   // 审核状态
        breDO.setNucleus(0);   // 核销状态
        breDO.setCse(0);       // 费用状态
        breDO.setInvoice(0);   // 发票状态
        breDO.setCheck(0);     // 核对状态
        breDO.setSource("BUY"); // 来源
        // 1.3获取当前登录用户
        try {
            // TODO 测试阶段，采用模拟数据
            //UserDTO currentUser = userHolder.getCurrentUser();
            breDO.setUser("xiaoliu"); // 制单人（当前登录用户）
            UserDTO currentUser = userHolder.getCurrentUser();
            // 设置制单人（当前登录用户）
            breDO.setUser(currentUser.getUsername());
            // 设置所属组织
            breDO.setFrame(currentUser.getFrameName());

            // 1.4 判断单据编号是否已存在
            Long count = this.lambdaQuery()
                    .eq(BreDO::getNumber, breDO.getNumber())
                    .count();
            if(count > 0){
                throw new RuntimeException("新增采购退货单失败，采购退货单已存在！！");
            }

            // 1.5保存数据到bre表
            this.save(breDO);

            // 3.处理明细
            List<BreInfoDO> breInfoList = purchaseReturnAddDTO.getDetails().stream().map(detail -> {
                BreInfoDO breInfoDO = new BreInfoDO();

                //拷贝相同字段
                BeanUtils.copyProperties(detail, breInfoDO);

                // 从goods表查出商品id
                String goodsId = iGoodsService.findGoodsId(detail.getGoods(), detail.getNumber(), detail.getSpec());
                breInfoDO.setGoods(goodsId);
                breInfoDO.setPid(breDO.getId());
                return breInfoDO;
            }).collect(Collectors.toList());

            // 4.批量插入bre_info表
            iBreInfoService.saveBatch(breInfoList);

            // 5.返回数据
            return breDO.getId();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * @author xiaoliu
     * @param purchaseReturnQuery
     * @return QueryWrapper<BreDO>
     * 获取采购退货单查询包装类（用户根据哪些字段查询，根据前端用户传来的请求对象，得到 mybatis 框架支持的查询类）
     */
    //@Override
    public QueryWrapper<BreDO> getQueryWrapper(PurchaseReturnQuery purchaseReturnQuery) {
        QueryWrapper<BreDO> queryWrapper = new QueryWrapper<>();
        if (purchaseReturnQuery == null) {
            // 查询条件为空，返回空wrapper
            return queryWrapper;
        }

        // 获取请求中的各个字段
        String name = purchaseReturnQuery.getName();
        String number = purchaseReturnQuery.getNumber();
        String supplier = purchaseReturnQuery.getSupplier();
        String createUser = purchaseReturnQuery.getCreateUser();
        LocalDateTime timeStart = purchaseReturnQuery.getTimeStart();
        LocalDateTime timeEnd = purchaseReturnQuery.getTimeEnd();
        String people = purchaseReturnQuery.getPeople();
        Integer examine = purchaseReturnQuery.getExamine();
        Integer nucleus = purchaseReturnQuery.getNucleus();
        Integer cse = purchaseReturnQuery.getCse();
        Integer invoice = purchaseReturnQuery.getInvoice();
        Integer checkStatus = purchaseReturnQuery.getCheckStatus();
        String data = purchaseReturnQuery.getData();

        // 根据请求中的各个字段，进行条件拼接
        queryWrapper
                // 单据编号精确查询
                .eq(StringUtils.isNotBlank(number), "number", number)
                // 供应商
                .eq(supplier != null, "supplier", supplier)
                // 关联人员
                .eq(people != null, "people", people)
                // 制单人
                .eq(createUser != null, "`user`", createUser)
                // 审核状态
                .eq(examine != null, "examine", examine)
                // 核销状态
                .eq(nucleus != null, "nucleus", nucleus)
                // 费用状态
                .eq(cse != null, "cse", cse)
                // 发票状态
                .eq(invoice != null, "invoice", invoice)
                // 核对状态
                .eq(checkStatus != null, "`check`", checkStatus)
                // 备注模糊查询
                .like(StringUtils.isNotBlank(data), "data", data);

        // 商品名称需联表模糊查询
        // TODO 后期做性能优化
        if (StringUtils.isNotBlank(name)) {
            queryWrapper.inSql("id",
                    String.format(
                            "SELECT DISTINCT bi.pid FROM bre_info bi " +
                                    "JOIN goods g ON bi.goods = g.id " +
                                    "WHERE g.name LIKE '%%%s%%'",
                            name.replace("'", "''") // 防止注入
                    )
            );
        }

        // 单据时间区间
        if (timeStart != null && timeEnd != null) {
            queryWrapper.between("time", timeStart, timeEnd);
        } else if (timeStart != null) {
            queryWrapper.ge("time", timeStart);
        } else if (timeEnd != null) {
            queryWrapper.le("time", timeEnd);
        }

        // 默认排序（按创建时间降序）
        queryWrapper.orderByDesc("time");

        return queryWrapper;
    }

    /**
     * 更新 bre 表
     */
    public void updateBreDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        BreDO breDO = new BreDO();
        String id = purchaseUpdateDTO.getPid();
        try {
            BeanUtils.copyProperties(purchaseUpdateDTO, breDO);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.update(breDO, new LambdaQueryWrapper<BreDO>().eq(BreDO::getId, id));
    }

    /**
     * 审核和反审核的实现类
     */
    @Override
    @Transactional
    public JsonVO<Integer> checkOut(CheckOutReturnGoodsDTO checkOutReturnGoodsDTO) {
        String[] pids = checkOutReturnGoodsDTO.getPids();
        /*将所有订单核对*/
        if (checkOutReturnGoodsDTO.getType() == 0) {
            for (String pid : pids) {
                try {
                    if (StrUtil.isNotBlank(pid)) {
                        breMapper.checkOut(pid);
                    }
                    else return JsonVO.fail(0);
                } catch (Exception e) {
                    throw new RuntimeException("核对失败");
                }
            }
        }
        /*将所有订单反核对*/
        if (checkOutReturnGoodsDTO.getType() == 1) {
            for (String pid : pids) {
                try {
                    if (StrUtil.isNotBlank(pid)) {
                        breMapper.checkOut(pid);
                    }
                    else return JsonVO.fail(0);
                    breMapper.notCheckOut(pid);
                } catch (Exception e) {
                    throw new RuntimeException("反核对失败");
                }
            }
        }
        return JsonVO.success(1);
    }
}
