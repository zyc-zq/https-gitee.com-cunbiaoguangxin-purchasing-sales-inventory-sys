package com.zeroone.star.capital.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ReflectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.capital.DO.*;
import com.zeroone.star.capital.DO.BuyDO;
import com.zeroone.star.capital.mapper.*;

import com.zeroone.star.project.components.user.UserDTO;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDetailDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDetailDTO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetDetailVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.purchase.DO.*;
import com.zeroone.star.purchase.mapper.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Slf4j
@Service
@Transactional
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {
    @Resource
    private UserHolder userHolder;

    @Resource
    private BillMapper billMapper;
    @Resource
    private BillInfoMapper billInfoMapper;
    @Resource
    private ImyMapper imyMapper;
    @Resource
    private OmyMapper omyMapper;
    @Resource
    private SellMapper sellMapper;
    @Resource
    private SreMapper sreMapper;
    @Resource
    private IceMapper iceMapper;
    @Resource
    private BuyMapper buyMapper;
    @Resource
    private BreMapper breMapper;
    @Resource
    private OceMapper oceMapper;

    @Resource
    private ImyBillMapper imyBillMapper;
    @Resource
    private OmyBillMapper omyBillMapper;
    @Resource
    private SellBillMapper sellBillMapper;
    @Resource
    private SreBillMapper sreBillMapper;
    @Resource
    private IceBillMapper iceBillMapper;
    @Resource
    private BuyBillMapper buyBillMapper;
    @Resource
    private BreBillMapper breBillMapper;
    @Resource
    private OceBillMapper oceBillMapper;
    // 统一管理 *Mapper,*BillMapper
    private Map<String, BaseMapper<?>> mapperMap;
    private Map<String, BaseMapper<?>> billMapperMap;
    @PostConstruct
    public void init() {
        mapperMap = new HashMap<>();
        mapperMap.put("imy", imyMapper);
        mapperMap.put("omy", omyMapper);
        mapperMap.put("sell", sellMapper);
        mapperMap.put("sre", sreMapper);
        mapperMap.put("ice", iceMapper);
        mapperMap.put("buy", buyMapper);
        mapperMap.put("bre", breMapper);
        mapperMap.put("oce", oceMapper);


        billMapperMap = new HashMap<>();
        billMapperMap.put("imy", imyBillMapper);
        billMapperMap.put("omy", omyBillMapper);
        billMapperMap.put("sell", sellBillMapper);
        billMapperMap.put("sre", sreBillMapper);
        billMapperMap.put("ice", iceBillMapper);
        billMapperMap.put("buy", buyBillMapper);
        billMapperMap.put("bre", breBillMapper);
        billMapperMap.put("oce", oceBillMapper);
    }



    /**
     * 获取核销单详情
     *
     * @param id 核销单id
     * @return JsonVO<VerificationSheetDTO>
     * @author: a
     * @date: 2025/10/28
     */

    @Override
    public VerificationSheetVO getVSDetailById(String id) {
        VerificationSheetVO vsVO = new VerificationSheetVO();
        // 1. 查询核销单主表
        BillDO billDO = billMapper.selectById(id);
        if(billDO == null){
            throw new RuntimeException("未找到核销单，id=" + id);
        }
        // 2. 查询核销单详情
        List<BillInfoDO> billInfoDOS = billInfoMapper.selectList(
                new QueryWrapper<BillInfoDO>().eq("pid", id)
        );
        List<VerificationSheetDetailVO> details = new ArrayList<>();
        if (billInfoDOS == null || billInfoDOS.isEmpty()) {
            vsVO.setDetail(details);
            return vsVO;
        }
        // 查询关联单据数据
        for (BillInfoDO billInfoDO : billInfoDOS) {
            String mold = billInfoDO.getMold();
            String source = billInfoDO.getSource();

            // 3. 根据单据类型(mold)和关联单据id(source)查询关联单据数据，如bre
            Object data = getBillByMoldAndId(mold, source);
            if (data == null) continue;


            BigDecimal money = billInfoDO.getMoney(); // 核销金额
            BigDecimal total; // 单据金额
            BigDecimal amount = BigDecimal.ZERO; // 已核销金额
            BigDecimal anwo; // 未核销金额
            LocalDateTime time;
            switch (mold) {
                case "imy": {
                    ImyDO imy = (ImyDO) data;
                    total = imy.getTotal();
                    time = imy.getTime();
                    String pid = imy.getId();
                    ImyBillDO imyBillDO = imyBillMapper.selectOne(
                            new QueryWrapper<ImyBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (imyBillDO != null && imyBillDO.getMoney() != null) {
                        amount = imyBillDO.getMoney();
                    }
                    break;
                }
                case "omy": {
                    OmyDO omy = (OmyDO) data;
                    total = omy.getTotal();
                    time = omy.getTime();
                    String pid = omy.getId();
                    OmyBillDO omyBillDO = omyBillMapper.selectOne(
                            new QueryWrapper<OmyBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (omyBillDO != null && omyBillDO.getMoney() != null) {
                        amount = omyBillDO.getMoney();
                    }
                    break;
                }
                case "sell": {
                    SellDO sell = (SellDO) data;
                    total = sell.getTotal();
                    time = sell.getTime();
                    String pid = sell.getId();
                    SellBillDO sellBillDO = sellBillMapper.selectOne(
                            new QueryWrapper<SellBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (sellBillDO != null && sellBillDO.getMoney() != null) {
                        amount = sellBillDO.getMoney();
                    }
                    break;
                }
                case "sre": {
                    SreDO sre = (SreDO) data;
                    total = sre.getTotal();
                    time = sre.getTime();
                    String pid = sre.getId();
                    SreBillDO sreBillDO = sreBillMapper.selectOne(
                            new QueryWrapper<SreBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (sreBillDO != null && sreBillDO.getMoney() != null) {
                        amount = sreBillDO.getMoney();
                    }
                    break;
                }
                case "ice": {
                    IceDO ice = (IceDO) data;
                    total = ice.getTotal();
                    time = ice.getTime();
                    String pid = ice.getId();
                    IceBillDO iceBillDO = iceBillMapper.selectOne(
                            new QueryWrapper<IceBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (iceBillDO != null && iceBillDO.getMoney() != null) {
                        amount = iceBillDO.getMoney();
                    }
                    break;
                }
                case "buy": {
                    BuyDO buy = (BuyDO) data;
                    total = buy.getTotal();
                    time = buy.getTime();
                    String pid = buy.getId();
                    BuyBillDO buyBillDO = buyBillMapper.selectOne(
                            new QueryWrapper<BuyBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (buyBillDO != null && buyBillDO.getMoney() != null) {
                        amount = buyBillDO.getMoney();
                    }
                    break;
                }
                case "bre": {
                    BreDO bre = (BreDO) data;
                    total = bre.getTotal();
                    time = bre.getTime();
                    String pid = bre.getId();
                    BreBillDO breBillDO = breBillMapper.selectOne(
                            new QueryWrapper<BreBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (breBillDO != null && breBillDO.getMoney() != null) {
                        amount = breBillDO.getMoney();
                    }
                    break;
                }
                case "oce": {
                    OceDO oce = (OceDO) data;
                    total = oce.getTotal();
                    time = oce.getTime();
                    String pid = oce.getId();
                    OceBillDO oceBillDO = oceBillMapper.selectOne(
                            new QueryWrapper<OceBillDO>().eq("pid", pid).eq("source", billInfoDO.getId())
                    );
                    if (oceBillDO != null && oceBillDO.getMoney() != null) {
                        amount = oceBillDO.getMoney();
                    }
                    break;
                }
                default:
                    throw new IllegalArgumentException("不支持的单据类型：" + mold);
            }
            anwo = total.subtract(amount);
            VerificationSheetDetailVO  vsDetailVO = new VerificationSheetDetailVO();
            vsDetailVO.setBill(billInfoDO.getBill());
            vsDetailVO.setMold(billInfoDO.getMold());
            vsDetailVO.setTime(time);
            vsDetailVO.setNumber(billInfoDO.getSource());
            vsDetailVO.setTotal(total);
            vsDetailVO.setAmount(amount);
            vsDetailVO.setAnwo(anwo);
            vsDetailVO.setMoney(money);

            details.add(vsDetailVO);
        }

        // 7. 封装主表数据
        BeanUtil.copyProperties(billDO, vsVO);
        vsVO.setDetail(details);
        return vsVO;
    }

    /**
     * 添加核销单
     *
     * @param vsAddDTO 核销单数据
     * @return JsonVO<VerificationSheetAddVO>
     * @author: a
     * @date: 2025/10/30
     */
    @Override
    public VerificationSheetAddVO addVS(VerificationSheetAddDTO vsAddDTO, String token) {
        // 1.添加到核销单主表(bill)
        // 1.1 vsAddDTO 转换为 BillDO
        BillDO billDO = new BillDO();
        BeanUtil.copyProperties(vsAddDTO, billDO);
        // 获取制单人
//        try {
//            UserDTO currentUser = userHolder.getCurrentUser();
//            System.out.println(currentUser);
//            billDO.setUser(currentUser.getUsername());
//        } catch (Exception e) {
//            log.warn("获取当前用户失败{}", e);
//            return VerificationSheetAddVO.builder()
//                    .msg("获取当前用户失败")
//                    .id(null)
//                    .build();
//        }
        billDO.setUser("admin");
        // 1.2 添加到核销单主表
        billMapper.insert(billDO);
        // 1.3 获取核销单id
        String billId = billDO.getId();

        for(VerificationSheetAddDetailDTO detail: vsAddDTO.getDetail()){
            // 2.添加到核销单详情表bill_info
            BillInfoDO billInfoDO = new BillInfoDO();
            billInfoDO.setBill(detail.getBill());
            billInfoDO.setMold(detail.getMold());
            billInfoDO.setMoney(detail.getMoney());
            billInfoDO.setPid(billId);
            billInfoDO.setSource(detail.getSource());

            billInfoMapper.insert(billInfoDO);

            // 3.添加关联单据核销单，如bre_bill
            String mold = detail.getMold();

            switch (mold) {
                case "imy": {
                    ImyBillDO imyBillDO = new ImyBillDO();

                    imyBillDO.setPid(detail.getSource());
                    imyBillDO.setType(detail.getBill());
                    imyBillDO.setSource(billInfoDO.getId());
                    imyBillDO.setTime(detail.getTime());
                    imyBillDO.setMoney(detail.getMoney());
                    imyBillMapper.insert(imyBillDO);

                    break;
                }
                case "omy": {
                    OmyBillDO omyBillDO = new OmyBillDO();

                    omyBillDO.setPid(detail.getSource());
                    omyBillDO.setType(detail.getBill());
                    omyBillDO.setSource(billInfoDO.getId());
                    omyBillDO.setTime(detail.getTime());
                    omyBillDO.setMoney(detail.getMoney());

                    omyBillMapper.insert(omyBillDO);
                    break;
                }
                case "sell": {
                    SellBillDO sellBillDO = new SellBillDO();

                    sellBillDO.setPid(detail.getSource());
                    sellBillDO.setType(detail.getBill());
                    sellBillDO.setSource(billInfoDO.getId());
                    sellBillDO.setTime(detail.getTime());
                    sellBillDO.setMoney(detail.getMoney());
                    sellBillMapper.insert(sellBillDO);
                    break;
                }
                case "sre": {
                    SreBillDO sreBillDO = new SreBillDO();
                    sreBillDO.setPid(detail.getSource());
                    sreBillDO.setType(detail.getBill());
                    sreBillDO.setSource(billInfoDO.getId());
                    sreBillDO.setTime(detail.getTime());
                    sreBillDO.setMoney(detail.getMoney());
                    sreBillMapper.insert(sreBillDO);
                    break;
                }
                case "ice": {
                    IceBillDO iceBillDO = new IceBillDO();
                    iceBillDO.setPid(detail.getSource());
                    iceBillDO.setType(detail.getBill());
                    iceBillDO.setSource(billInfoDO.getId());
                    iceBillDO.setTime(detail.getTime());
                    iceBillDO.setMoney(detail.getMoney());
                    iceBillMapper.insert(iceBillDO);
                    break;
                }
                case "buy": {
                    BuyBillDO buyBillDO = new BuyBillDO();
                    buyBillDO.setPid(detail.getSource());
                    buyBillDO.setType(detail.getBill());
                    buyBillDO.setSource(billInfoDO.getId());
                    buyBillDO.setTime(detail.getTime());
                    buyBillDO.setMoney(detail.getMoney());
                    buyBillMapper.insert(buyBillDO);
                    break;
                }
                case "bre": {
                    BreBillDO breBillDO = new BreBillDO();
                    breBillDO.setPid(detail.getSource());
                    breBillDO.setType(detail.getBill());
                    breBillDO.setSource(billInfoDO.getId());
                    breBillDO.setTime(detail.getTime());
                    breBillDO.setMoney(detail.getMoney());
                    breBillMapper.insert(breBillDO);
                    break;
                }
                case "oce": {
                    OceBillDO oceBillDO = new OceBillDO();
                    oceBillDO.setPid(detail.getSource());
                    oceBillDO.setType(detail.getBill());
                    oceBillDO.setSource(billInfoDO.getId());
                    oceBillDO.setTime(detail.getTime());
                    oceBillDO.setMoney(detail.getMoney());
                    oceBillMapper.insert(oceBillDO);
                    break;
                }
                default:
                    throw new IllegalArgumentException("不支持的单据类型：" + mold);
            }
        }

        // 4.返回
        return VerificationSheetAddVO.builder()
                .msg("success")
                .id(billId)
                .build();
    }

    /**
     * 修改核销单
     *
     * @param vsModifyDTO 修改核销单数据
     * @return JsonVO<VerificationSheetModifyVO>
     * @author: a
     * @date: 2025/10/30
     */
    @Override
    public VerificationSheetModifyVO updateVS(VerificationSheetModifyDTO vsModifyDTO, String token) {
        // 1. 更新主表
        BillDO billDO = new BillDO();
        BeanUtil.copyProperties(vsModifyDTO, billDO);

//        try {
//            UserDTO currentUser = userHolder.getCurrentUser();
//            billDO.setUser(currentUser.getUsername());
//        } catch (Exception e) {
//            log.warn("获取当前用户失败", e);
//            return VerificationSheetModifyVO.builder()
//                    .msg("获取当前用户失败")
//                    .id(null)
//                    .build();
//        }
        billDO.setUser("admin");

        int i = billMapper.updateById(billDO);
        if (i == 0) {
            return VerificationSheetModifyVO.builder()
                    .msg("主表更新失败：id=" + billDO.getId())
                    .id(null)
                    .build();
        }

        String billId = billDO.getId();

        // ===============================
        // 2. 删除旧的明细和关联单据
        // ===============================
        List<BillInfoDO> oldDetails = billInfoMapper.selectList(
                new QueryWrapper<BillInfoDO>().eq("pid", billId)
        );

        for (BillInfoDO old : oldDetails) {
            String mold = old.getMold();

            // 删除对应 *_bill 表中的记录（根据 source = billInfo.id）
            BaseMapper billMapper = (BaseMapper) billMapperMap.get(mold);
            if (billMapper != null) {
                billMapper.delete(new QueryWrapper<>().eq("source", old.getId()));
            }
        }

        // 删除 bill_info 记录
        billInfoMapper.delete(new QueryWrapper<BillInfoDO>().eq("pid", billId));
        log.info("删除核销单 [{}] 旧的明细记录 {} 条", billId, oldDetails.size());

        // ===============================
        // 3. 重新插入新的明细与关联单据
        // ===============================
        for (VerificationSheetModifyDetailDTO detail : vsModifyDTO.getDetail()) {
            // 插入新的 bill_info
            BillInfoDO billInfoDO = new BillInfoDO();
            billInfoDO.setBill(detail.getBill());
            billInfoDO.setMold(detail.getMold());
            billInfoDO.setMoney(detail.getMoney());
            billInfoDO.setPid(billId);
            billInfoDO.setSource(detail.getSource());
            billInfoMapper.insert(billInfoDO);

            // 插入新的关联单据（根据 mold）
            String mold = detail.getMold();
            switch (mold) {
                case "imy": {
                    ImyBillDO imyBillDO = new ImyBillDO();
                    imyBillDO.setPid(detail.getSource());
                    imyBillDO.setType(detail.getBill());
                    imyBillDO.setSource(billInfoDO.getId());
                    imyBillDO.setTime(detail.getTime());
                    imyBillDO.setMoney(detail.getMoney());
                    imyBillMapper.insert(imyBillDO);
                    break;
                }
                case "omy": {
                    OmyBillDO omyBillDO = new OmyBillDO();
                    omyBillDO.setPid(detail.getSource());
                    omyBillDO.setType(detail.getBill());
                    omyBillDO.setSource(billInfoDO.getId());
                    omyBillDO.setTime(detail.getTime());
                    omyBillDO.setMoney(detail.getMoney());
                    omyBillMapper.insert(omyBillDO);
                    break;
                }
                case "sell": {
                    SellBillDO sellBillDO = new SellBillDO();
                    sellBillDO.setPid(detail.getSource());
                    sellBillDO.setType(detail.getBill());
                    sellBillDO.setSource(billInfoDO.getId());
                    sellBillDO.setTime(detail.getTime());
                    sellBillDO.setMoney(detail.getMoney());
                    sellBillMapper.insert(sellBillDO);
                    break;
                }
                case "sre": {
                    SreBillDO sreBillDO = new SreBillDO();
                    sreBillDO.setPid(detail.getSource());
                    sreBillDO.setType(detail.getBill());
                    sreBillDO.setSource(billInfoDO.getId());
                    sreBillDO.setTime(detail.getTime());
                    sreBillDO.setMoney(detail.getMoney());
                    sreBillMapper.insert(sreBillDO);
                    break;
                }
                case "ice": {
                    IceBillDO iceBillDO = new IceBillDO();
                    iceBillDO.setPid(detail.getSource());
                    iceBillDO.setType(detail.getBill());
                    iceBillDO.setSource(billInfoDO.getId());
                    iceBillDO.setTime(detail.getTime());
                    iceBillDO.setMoney(detail.getMoney());
                    iceBillMapper.insert(iceBillDO);
                    break;
                }
                case "buy": {
                    BuyBillDO buyBillDO = new BuyBillDO();
                    buyBillDO.setPid(detail.getSource());
                    buyBillDO.setType(detail.getBill());
                    buyBillDO.setSource(billInfoDO.getId());
                    buyBillDO.setTime(detail.getTime());
                    buyBillDO.setMoney(detail.getMoney());
                    buyBillMapper.insert(buyBillDO);
                    break;
                }
                case "bre": {
                    BreBillDO breBillDO = new BreBillDO();
                    breBillDO.setPid(detail.getSource());
                    breBillDO.setType(detail.getBill());
                    breBillDO.setSource(billInfoDO.getId());
                    breBillDO.setTime(detail.getTime());
                    breBillDO.setMoney(detail.getMoney());
                    breBillMapper.insert(breBillDO);
                    break;
                }
                case "oce": {
                    OceBillDO oceBillDO = new OceBillDO();
                    oceBillDO.setPid(detail.getSource());
                    oceBillDO.setType(detail.getBill());
                    oceBillDO.setSource(billInfoDO.getId());
                    oceBillDO.setTime(detail.getTime());
                    oceBillDO.setMoney(detail.getMoney());
                    oceBillMapper.insert(oceBillDO);
                    break;
                }
                default:
                    throw new IllegalArgumentException("不支持的单据类型：" + mold);
            }
        }

        // ===============================
        // 4. 返回
        // ===============================
        return VerificationSheetModifyVO.builder()
                .msg("success")
                .id(billId)
                .build();
    }

//    @Override
//    public VerificationSheetModifyVO updateVS(VerificationSheetModifyDTO vsModifyDTO, String token) {
//        // 1. 修改核销单主表
//        BillDO billDO = new BillDO();
//        BeanUtil.copyProperties(vsModifyDTO, billDO);
//        // 获取制单人id
//        try {
//            UserDTO currentUser = userHolder.getCurrentUser();
//            billDO.setUser(currentUser.getUsername());
//        } catch (Exception e) {
//            log.warn("获取当前用户失败", e);
//            return VerificationSheetModifyVO.builder()
//                    .msg("获取当前用户失败")
//                    .id(null)
//                    .build();
//        }
//        //billDO.setUser("admin");
//        int i = billMapper.updateById(billDO);
//        if(i == 0){
//            return VerificationSheetModifyVO.builder()
//                    .msg("主表更新失败：id=" + billDO.getId())
//                    .id(null)
//                    .build();
//        }
//        String billId = billDO.getId();
//
//        // 2. 遍历详情列表：根据id判断是否更新或新增
//        for(VerificationSheetModifyDetailDTO detail: vsModifyDTO.getDetail()) {
//            // 2.1构建billInfoDO
//            BillInfoDO billInfoDO = new BillInfoDO();
//            billInfoDO.setBill(detail.getBill());
//            billInfoDO.setMold(detail.getMold());
//            billInfoDO.setMoney(detail.getMoney());
//            billInfoDO.setPid(billId);
//            billInfoDO.setSource(detail.getSource());
//
//            BillInfoDO existing = billInfoMapper.selectById(detail.getId());
//            if (existing != null) {
//                // 更新
//                billInfoDO.setId(detail.getId());
//                billInfoMapper.updateById(billInfoDO);
//            } else {
//                // 新增
//                billInfoDO.setId(null);
//                billInfoMapper.insert(billInfoDO);
//            }
//
//            // 3. 同步更新/新增关联单据
//            syncRelatedBill(detail, billInfoDO);
//        }
//        return VerificationSheetModifyVO.builder()
//                .msg("success")
//                .id(billId)
//                .build();
//    }

    /**
     * 根据单据类型和id查询单据信息
     *
     * @param mold 单据类型
     * @param id   单据id
     * @return 单据信息
     * @author: a
     * @date: 2025/10/28
     */
    public <T> T getBillByMoldAndId(String mold, String id) {
        BaseMapper<T> mapper = (BaseMapper<T>) mapperMap.get(mold);
        if (mapper == null) {
            throw new IllegalArgumentException("不支持的单据类型：" + mold);
        }
        return mapper.selectById(id);
    }


    private void syncRelatedBill(Object detail, BillInfoDO billInfoDO) {
        String mold = (String) ReflectUtil.getFieldValue(detail, "mold");
        String bill = (String) ReflectUtil.getFieldValue(detail, "bill");
        String source = (String) ReflectUtil.getFieldValue(detail, "source");
        BigDecimal money = (BigDecimal) ReflectUtil.getFieldValue(detail, "money");
        LocalDateTime time = (LocalDateTime) ReflectUtil.getFieldValue(detail, "time");

        // 根据 mold 调用 upsert
        switch (mold) {
            case "imy":
                upsertRelated(imyBillMapper, new ImyBillDO(), detail, billInfoDO);
                break;
            case "omy":
                upsertRelated(omyBillMapper, new OmyBillDO(), detail, billInfoDO);
                break;
            case "sell":
                upsertRelated(sellBillMapper, new SellBillDO(), detail, billInfoDO);
                break;
            case "sre":
                upsertRelated(sreBillMapper, new SreBillDO(), detail, billInfoDO);
                break;
            case "ice":
                upsertRelated(iceBillMapper, new IceBillDO(), detail, billInfoDO);
                break;
            case "buy":
                upsertRelated(buyBillMapper, new BuyBillDO(), detail, billInfoDO);
                break;
            case "bre":
                upsertRelated(breBillMapper, new BreBillDO(), detail, billInfoDO);
                break;
            case "oce":
                upsertRelated(oceBillMapper, new OceBillDO(), detail, billInfoDO);
                break;
            default:
                log.warn("未知单据类型：{}", mold);
        }
    }


    /**
     * 通用 upsert 方法（根据 id 判断：存在则更新，否则新增）
     */
    private <T> void upsertRelated(BaseMapper<T> mapper, T entity,
                                   Object detail, BillInfoDO billInfoDO) {
        // ✅ 使用 Hutool BeanUtil 拷贝字段（忽略空值）
        BeanUtil.copyProperties(detail, entity, CopyOptions.create().ignoreNullValue());

        // ✅ 用反射统一设置公共字段（根据实际数据库结构调整）
        ReflectUtil.setFieldValue(entity, "pid", ReflectUtil.getFieldValue(detail, "source"));       // 来源id
        ReflectUtil.setFieldValue(entity, "type", ReflectUtil.getFieldValue(detail, "bill"));        // 单据类型
        ReflectUtil.setFieldValue(entity, "source", billInfoDO.getId());                             // 对应核销详情id
        ReflectUtil.setFieldValue(entity, "time", ReflectUtil.getFieldValue(detail, "time"));        // 时间
        ReflectUtil.setFieldValue(entity, "money", ReflectUtil.getFieldValue(detail, "money"));      // 金额

        // ✅ 获取 id 判断是否存在
        Object detailId = ReflectUtil.getFieldValue(entity, "id");
        if (detailId != null) {
            T existing = mapper.selectById((Serializable) detailId);
            if (existing != null) {
                int updated = mapper.updateById(entity);
                log.info("关联单据 [{}] 更新成功, id={}, 影响行数={}",
                        entity.getClass().getSimpleName(), detailId, updated);
                return;
            }
        }

        // ✅ 不存在则新增
        ReflectUtil.setFieldValue(entity, "id", null);
        int inserted = mapper.insert(entity);
        log.info("关联单据 [{}] 新增成功, 影响行数={}",
                entity.getClass().getSimpleName(), inserted);
    }

}
