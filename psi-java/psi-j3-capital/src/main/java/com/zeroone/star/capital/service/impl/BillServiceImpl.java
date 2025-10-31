package com.zeroone.star.capital.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.capital.DO.*;
import com.zeroone.star.capital.DO.BuyDO;
import com.zeroone.star.capital.mapper.*;

import com.zeroone.star.project.components.user.UserDTO;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetAddDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetModifyDTO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.capital.utils.StatusConvertUtil;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetDetailDTO;
import com.zeroone.star.project.vo.j3.capital.Extension;
import com.zeroone.star.project.vo.j3.capital.SourceData;
import com.zeroone.star.purchase.DO.*;
import com.zeroone.star.purchase.mapper.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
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
    /**
     * 存放所有关联的表
     *
     * @author: a
     * @date: 2025/10/28
     */
    private Map<String, BaseMapper<?>> mapperMap;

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
    public VerificationSheetDTO getVSDetailById(String id) {
        VerificationSheetDTO vsDTO = new VerificationSheetDTO();

        // 1. 查询核销单主表
        BillDO billDO = billMapper.selectById(id);

        // 2. 查询核销单详情
        List<BillInfoDO> billInfoDOS = billInfoMapper.selectList(
                new QueryWrapper<BillInfoDO>().eq("pid", id)
        );

        for (BillInfoDO billInfoDO : billInfoDOS) {
            String mold = billInfoDO.getMold();
            String source = billInfoDO.getSource();

            // 3. 查询关联单据数据
            Object data = getBillByMoldAndId(mold, source);
            if (data == null) continue;

            // 4. 查询对应的 BillDO
            Object info = getBillDetailByMoldAndId(mold, source);
            if (info == null) continue;

            // 5. 填充源数据
            SourceData sourceData = new SourceData();
            sourceData.setId(source);
            sourceData = fillSourceData(sourceData, data, info, mold);

            // 6. 封装核销单详情
            VerificationSheetDetailDTO vsdetail = new VerificationSheetDetailDTO();
            BeanUtil.copyProperties(billInfoDO, vsdetail);
            vsdetail.setSourceData(sourceData);

            Map<String, String> extension = new HashMap<>();
            extension.put("bill", StatusConvertUtil.bill(billInfoDO.getBill()));
            extension.put("mold", StatusConvertUtil.mold(billInfoDO.getMold()));
            vsdetail.setExtension(extension);

            vsDTO.getDetail().add(vsdetail);
        }

        // 7. 封装主表数据
        BeanUtil.copyProperties(billDO, vsDTO);
        return vsDTO;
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
        // 0. 参数检查
        // 会把前后空格去掉后判断是否为空，避免用户传 " " 这种无效编号。
        if (vsAddDTO == null || vsAddDTO.getNumber() == null || vsAddDTO.getNumber().trim().isEmpty()) {
            return VerificationSheetAddVO.builder()
                    .msg("单据编号不能为空")
                    .id(null)
                    .build();
        }

        // 1. 判断单据编号是否重复
        QueryWrapper<BillDO> wrapper = new QueryWrapper<>();
        wrapper.eq("number", vsAddDTO.getNumber());
        int count = Math.toIntExact(billMapper.selectCount(wrapper));  // 查询符合条件的记录数

        if (count > 0) {
            return VerificationSheetAddVO.builder()
                    .msg("该单据编号已存在，禁止重复添加")
                    .id(null)  // 或者返回已有记录的 id（自己处理）
                    .build();
        }


        // 1.添加到核销单主表(bill)
        // 1.1 vsAddDTO 转换为 BillDO
        BillDO billDO = new BillDO();
        BeanUtil.copyProperties(vsAddDTO, billDO);
        // 获取制单人
        try {
            UserDTO currentUser = userHolder.getCurrentUser();
            System.out.println(currentUser);
            billDO.setUser(currentUser.getUsername());
        } catch (Exception e) {
            log.warn("获取当前用户失败{}", e);
            return VerificationSheetAddVO.builder()
                    .msg("获取当前用户失败")
                    .id(null)
                    .build();
        }
        // 1.2 添加到核销单主表
        billMapper.insert(billDO);
        // 1.3 获取核销单id
        String id = billDO.getId();
        // 2.添加到核销单详情表(bill_info)
        // 2.1 vsAddDTO中的List<VerificationSheetAddDetailDTO> detail 转换为 BillInfoDO
        List<BillInfoDO> billInfoDOs = vsAddDTO.getDetail().stream()
                .map(detail -> {
                    BillInfoDO billInfoDO = new BillInfoDO();
                    BeanUtil.copyProperties(detail, billInfoDO);
                    billInfoDO.setPid(id);
                    return billInfoDO;
                }).collect(Collectors.toList());
        // 2.2 添加到核销单详情表
        billInfoMapper.insertBatch(billInfoDOs);
        // 3.返回
        return VerificationSheetAddVO.builder()
                .msg("success")
                .id(id)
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
        // 1. 修改核销单主表
        BillDO billDO = new BillDO();
        BeanUtil.copyProperties(vsModifyDTO, billDO);
        // 获取制单人id
        try {
            UserDTO currentUser = userHolder.getCurrentUser();
            billDO.setUser(currentUser.getUsername());
        } catch (Exception e) {
            log.warn("获取当前用户失败", e);
            return VerificationSheetModifyVO.builder()
                    .msg("获取当前用户失败")
                    .id(null)
                    .build();
        }
        billMapper.updateById(billDO);
        // 2. 修改核销单详情表
        List<BillInfoDO> billInfoDOS = vsModifyDTO.getDetail().stream()
                .map(detail -> {
                    BillInfoDO billInfoDO = new BillInfoDO();
                    BeanUtil.copyProperties(detail, billInfoDO);
                    billInfoDO.setPid(vsModifyDTO.getId());
                    return billInfoDO;
                })
                .collect(Collectors.toList());
        billInfoMapper.updateBatch(billInfoDOS);
        return VerificationSheetModifyVO.builder()
                .msg("success")
                .id(vsModifyDTO.getId())
                .build();
    }


    /**
     * 根据单据类型和ID查询对应的 BillDO
     */
    private Object getBillDetailByMoldAndId(String mold, String id) {
        switch (mold) {
            case "imy":
                return imyBillMapper.selectOne(new QueryWrapper<ImyBillDO>().eq("pid", id));
            case "omy":
                return omyBillMapper.selectOne(new QueryWrapper<OmyBillDO>().eq("pid", id));
            case "sell":
                return sellBillMapper.selectOne(new QueryWrapper<SellBillDO>().eq("pid", id));
            case "sre":
                return sreBillMapper.selectOne(new QueryWrapper<SreBillDO>().eq("pid", id));
            case "ice":
                return iceBillMapper.selectOne(new QueryWrapper<IceBillDO>().eq("pid", id));
            case "buy":
                return buyBillMapper.selectOne(new QueryWrapper<BuyBillDO>().eq("pid", id));
            case "bre":
                return breBillMapper.selectOne(new QueryWrapper<BreBillDO>().eq("pid", id));
            case "oce":
                return oceBillMapper.selectOne(new QueryWrapper<OceBillDO>().eq("pid", id));
            default:
                throw new IllegalArgumentException("不支持的单据类型：" + mold);
        }
    }

    /**
     * 根据单据类型和id查询单据信息
     *
     * @param mold 单据类型
     * @param id   单据id
     * @return 单据信息
     * @author: a
     * @date: 2025/10/28
     */
    @SuppressWarnings("unchecked")
    public <T> T getBillByMoldAndId(String mold, String id) {
        BaseMapper<T> mapper = (BaseMapper<T>) mapperMap.get(mold);
        if (mapper == null) {
            throw new IllegalArgumentException("不支持的单据类型：" + mold);
        }
        return mapper.selectById(id);
    }

    /**
     * 填充源数据
     *
     * @param sd   源数据
     * @param data 单据信息
     * @param info 单据详情信息
     * @param mold 单据类型
     * @return SourceData
     * @author: a
     * @date: 2025/10/28
     */
    private SourceData fillSourceData(SourceData sd, Object data, Object info, String mold) {
        if (sd == null || data == null || info == null) return sd;

        // 通用属性填充
        BeanUtil.copyProperties(data, sd);

        Extension extension = new Extension();

        BigDecimal total = null;
        BigDecimal billMoney = null;
        Integer nucleus = null;
        Integer examine = null;
        Integer check = null;
        Integer cse = null;
        Integer invoice = null;

        switch (mold) {
            case "imy":
                ImyDO imy = (ImyDO) data;
                ImyBillDO imyBill = (ImyBillDO) info;
                total = imy.getTotal();
                billMoney = imyBill.getMoney();
                nucleus = imy.getNucleus();
                examine = imy.getExamine();
                break;
            case "omy":
                OmyDO omy = (OmyDO) data;
                OmyBillDO omyBill = (OmyBillDO) info;
                total = omy.getTotal();
                billMoney = omyBill.getMoney();
                nucleus = omy.getNucleus();
                examine = omy.getExamine();
                break;
            case "sell":
                SellDO sell = (SellDO) data;
                SellBillDO sellBill = (SellBillDO) info;
                total = sell.getTotal();
                billMoney = sellBill.getMoney();
                nucleus = sell.getNucleus();
                examine = sell.getExamine();
                check = sell.getCheck();
                cse = sell.getCse();
                invoice = sell.getInvoice();
                break;
            case "sre":
                SreDO sre = (SreDO) data;
                SreBillDO sreBill = (SreBillDO) info;
                total = sre.getTotal();
                billMoney = sreBill.getMoney();
                nucleus = sre.getNucleus();
                examine = sre.getExamine();
                check = sre.getCheck();
                cse = sre.getCse();
                invoice = sre.getInvoice();
                break;
            case "ice":
                IceDO ice = (IceDO) data;
                IceBillDO iceBill = (IceBillDO) info;
                total = ice.getTotal();
                billMoney = iceBill.getMoney();
                nucleus = ice.getNucleus();
                examine = ice.getExamine();
                break;
            case "buy":
                BuyDO buy = (BuyDO) data;
                BuyBillDO buyBill = (BuyBillDO) info;
                total = buy.getTotal();
                billMoney = buyBill.getMoney();
                nucleus = buy.getNucleus();
                examine = buy.getExamine();
                check = buy.getCheck();
                cse = buy.getCse();
                invoice = buy.getInvoice();
                break;
            case "bre":
                BreDO bre = (BreDO) data;
                BreBillDO breBill = (BreBillDO) info;
                total = bre.getTotal();
                billMoney = breBill.getMoney();
                nucleus = bre.getNucleus();
                examine = bre.getExamine();
                check = bre.getCheck();
                cse = bre.getCse();
                invoice = bre.getInvoice();
                break;
            case "oce":
                OceDO oce = (OceDO) data;
                OceBillDO oceBill = (OceBillDO) info;
                total = oce.getTotal();
                billMoney = oceBill.getMoney();
                nucleus = oce.getNucleus();
                examine = oce.getExamine();
                break;
            default:
                throw new IllegalArgumentException("不支持的单据类型：" + mold);
        }

        // 通用 extension 填充
        extension.setAmount(total);
        extension.setAnwo(total.subtract(billMoney));
        extension.setNucleus(StatusConvertUtil.nucleus(nucleus));
        extension.setExamine(StatusConvertUtil.examine(examine));
        if (check != null) extension.setCheck(StatusConvertUtil.check(check));
        if (cse != null) extension.setCse(StatusConvertUtil.cse(cse));
        if (invoice != null) extension.setInvoice(StatusConvertUtil.invoice(invoice));

        sd.setExtension(extension);
        return sd;
    }
}
