package com.zeroone.star.capital.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zeroone.star.capital.DO.*;
import com.zeroone.star.capital.DO.BuyDO;
import com.zeroone.star.capital.mapper.*;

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
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {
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


//    private static final Map<String, Class<?>> MOLD_DO_MAP = new HashMap<>();
//
//    static {
//        MOLD_DO_MAP.put("imy", ImyDO.class);
//        MOLD_DO_MAP.put("omy", OmyDO.class);
//        MOLD_DO_MAP.put("sell", SellDO.class);
//        MOLD_DO_MAP.put("sre", SreDO.class);
//        MOLD_DO_MAP.put("ice", IceDO.class);
//        MOLD_DO_MAP.put("buy", BuyDO.class);
//        MOLD_DO_MAP.put("bre", BreDO.class);
//        MOLD_DO_MAP.put("oce", OceDO.class);
//    }

    /**
     * 根据单据类型获取对应的DO类
     *
     * @param mold 单据类型
     * @return 对应的DO类
     * @author: a
     * @date: 2025/10/28
     */
//    public static Class<?> getDoClass(String mold) {
//        return MOLD_DO_MAP.get(mold);
//    }
    /**
     * 存放所有关联的表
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
     * 根据单据类型和ID查询对应的 BillDO
     */
    private Object getBillDetailByMoldAndId(String mold, String id) {
        switch (mold) {
            case "imy": return imyBillMapper.selectOne(new QueryWrapper<ImyBillDO>().eq("pid", id));
            case "omy": return omyBillMapper.selectOne(new QueryWrapper<OmyBillDO>().eq("pid", id));
            case "sell": return sellBillMapper.selectOne(new QueryWrapper<SellBillDO>().eq("pid", id));
            case "sre": return sreBillMapper.selectOne(new QueryWrapper<SreBillDO>().eq("pid", id));
            case "ice": return iceBillMapper.selectOne(new QueryWrapper<IceBillDO>().eq("pid", id));
            case "buy": return buyBillMapper.selectOne(new QueryWrapper<BuyBillDO>().eq("pid", id));
            case "bre": return breBillMapper.selectOne(new QueryWrapper<BreBillDO>().eq("pid", id));
            case "oce": return oceBillMapper.selectOne(new QueryWrapper<OceBillDO>().eq("pid", id));
            default: throw new IllegalArgumentException("不支持的单据类型：" + mold);
        }
    }

//    @Override
//    public VerificationSheetDTO getVSDetailById(String id) {
//        VerificationSheetDTO vsDTO = new VerificationSheetDTO();
//        // 1.根据id查询核销单-bill表
//        BillDO billDO = billMapper.selectById(id);
//        // 2.根据pid(pid=id)查询核销单详情-bill_info表
//        QueryWrapper<BillInfoDO> qw = new QueryWrapper<>();
//        qw.eq("pid", id);
//        List<BillInfoDO> billInfoDOS = billInfoMapper.selectList(qw);
//        // 3.根据关联单据source和单据类型(mold)查询关联单据信息表和其详情表
//        for(BillInfoDO billInfoDO : billInfoDOS){
//            String mold = billInfoDO.getMold();//所有可能的表imy，omy，sell，sre，ice，buy，bre，oce
//            String source = billInfoDO.getSource();// 关联单据id
//
//            // 3.1根据mold获取对应的DO类
//            Class<?> doClass = getDoClass(mold);
//
//            // 3.2查询关联单据信息和其详情表
//            Object data = getBillByMoldAndId(mold, source);
//            if(data ==null) {
//                continue;  // 数据为空跳过
//            }
//            Object typedData = doClass.cast(data);
//
//            // 3.3将数据封装成SourceData
//            SourceData sourceData = new SourceData();
//            sourceData.setId(source);
//
//            if (typedData instanceof ImyDO) {
//                ImyDO imy = (ImyDO) typedData;
//                ImyBillDO imyBillDO = imyBillMapper.selectOne(
//                        new QueryWrapper<ImyBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, imy, imyBillDO, mold);
//            } else if (typedData instanceof OmyDO) {
//                OmyDO omy = (OmyDO) typedData;
//                OmyBillDO omyBillDO = omyBillMapper.selectOne(
//                        new QueryWrapper<OmyBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, omy, omyBillDO, mold);
//            } else if (typedData instanceof SellDO) {
//                SellDO sell = (SellDO) typedData;
//                SellBillDO sellBillDO = sellBillMapper.selectOne(
//                        new QueryWrapper<SellBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, sell, sellBillDO, mold);
//            } else if (typedData instanceof SreDO) {
//                SreDO sre = (SreDO) typedData;
//                SreBillDO sreBillDO = sreBillMapper.selectOne(
//                        new QueryWrapper<SreBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, sre, sreBillDO, mold);
//            } else if (typedData instanceof IceDO) {
//                IceDO ice = (IceDO) typedData;
//                IceBillDO iceBillDO = iceBillMapper.selectOne(
//                        new QueryWrapper<IceBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, ice, iceBillDO, mold);
//            } else if (typedData instanceof BuyDO) {
//                BuyDO buy = (BuyDO) typedData;
//                BuyBillDO buyBillDO = buyBillMapper.selectOne(
//                        new QueryWrapper<BuyBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, buy, buyBillDO, mold);
//            } else if (typedData instanceof BreDO) {
//                BreDO bre = (BreDO) typedData;
//                BreBillDO breBillDO = breBillMapper.selectOne(
//                        new QueryWrapper<BreBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, bre, breBillDO, mold);
//            } else if (typedData instanceof OceDO) {
//                OceDO oce = (OceDO) typedData;
//                OceBillDO oceBillDO = oceBillMapper.selectOne(
//                        new QueryWrapper<OceBillDO>().eq("pid", source)
//                );
//                sourceData = fillSourceData(sourceData, oce, oceBillDO, mold);
//            }
//            VerificationSheetDetailDTO vsdetail = new VerificationSheetDetailDTO();
//            BeanUtil.copyProperties(billInfoDO, vsdetail);
//            vsdetail.setSourceData(sourceData);
//            Map<String, String> extension = new HashMap<>();
//            extension.put("bill", StatusConvertUtil.bill(billInfoDO.getBill()));
//            extension.put("mold", StatusConvertUtil.mold(billInfoDO.getMold()));
//            vsdetail.setExtension(extension);
//            vsDTO.getDetail().add(vsdetail);
//
//        }
//        // 4.封装数据
//        BeanUtil.copyProperties(billDO, vsDTO);
//        return vsDTO;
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
     * @param sd 源数据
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

//    private SourceData fillSourceData(SourceData sd, Object data, Object info, String mold){
//        if(sd == null || data == null) return sd;
//
//        // 根据mold获取对应的DO类
//        Class<?> doClass = getDoClass(mold);
//        Object typedData = doClass.cast(data);
//
//        // 填充Extension
//        Extension extension = new Extension();
//        if(typedData instanceof ImyDO){
//            ImyDO imy = (ImyDO) typedData;
//            ImyBillDO imyBill = (ImyBillDO)info;
//            BeanUtil.copyProperties(imy, sd);
//            BigDecimal anwo = imy.getTotal().subtract(imyBill.getMoney());
//            extension.setAmount(imy.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(imy.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(imy.getExamine()));
//        }else if (typedData instanceof OmyDO) {
//            OmyDO omy = (OmyDO) typedData;
//            OmyBillDO omyBill = (OmyBillDO) info;
//            BeanUtil.copyProperties(omy, sd);
//            BigDecimal anwo = omy.getTotal().subtract(omyBill.getMoney());
//            extension.setAmount(omy.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(omy.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(omy.getExamine()));
//        } else if (typedData instanceof SellDO) {
//            SellDO sell = (SellDO) typedData;
//            SellBillDO sellBill = (SellBillDO) info;
//            BeanUtil.copyProperties(sell, sd);
//            BigDecimal anwo = sell.getTotal().subtract(sellBill.getMoney());
//            extension.setAmount(sell.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(sell.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(sell.getExamine()));
//            extension.setCheck(StatusConvertUtil.check(sell.getCheck()));
//            extension.setCse(StatusConvertUtil.cse(sell.getCse()));
//            extension.setInvoice(StatusConvertUtil.invoice(sell.getInvoice()));
//        } else if (typedData instanceof SreDO) {
//            SreDO sre = (SreDO) typedData;
//            SreBillDO sreBill = (SreBillDO) info;
//            BeanUtil.copyProperties(sre, sd);
//            BigDecimal anwo = sre.getTotal().subtract(sreBill.getMoney());
//            extension.setAmount(sre.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(sre.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(sre.getExamine()));
//            extension.setCheck(StatusConvertUtil.check(sre.getCheck()));
//            extension.setCse(StatusConvertUtil.cse(sre.getCse()));
//            extension.setInvoice(StatusConvertUtil.invoice(sre.getInvoice()));
//        } else if (typedData instanceof IceDO) {
//            IceDO ice = (IceDO) typedData;
//            IceBillDO iceBill = (IceBillDO) info;
//            BeanUtil.copyProperties(ice, sd);
//            BigDecimal anwo = ice.getTotal().subtract(iceBill.getMoney());
//            extension.setAmount(ice.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(ice.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(ice.getExamine()));
//        } else if (typedData instanceof BuyDO) {
//            BuyDO buy = (BuyDO) typedData;
//            BuyBillDO buyBill = (BuyBillDO) info;
//            BeanUtil.copyProperties(buy, sd);
//            BigDecimal anwo = buy.getTotal().subtract(buyBill.getMoney());
//            extension.setAmount(buy.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(buy.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(buy.getExamine()));
//            extension.setCheck(StatusConvertUtil.check(buy.getCheck()));
//            extension.setCse(StatusConvertUtil.cse(buy.getCse()));
//            extension.setInvoice(StatusConvertUtil.invoice(buy.getInvoice()));
//        } else if (typedData instanceof BreDO) {
//            BreDO bre = (BreDO) typedData;
//            BreBillDO breBill = (BreBillDO) info;
//            BeanUtil.copyProperties(bre, sd);
//            BigDecimal anwo = bre.getTotal().subtract(breBill.getMoney());
//            extension.setAmount(bre.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(bre.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(bre.getExamine()));
//            extension.setCheck(StatusConvertUtil.check(bre.getCheck()));
//            extension.setCse(StatusConvertUtil.cse(bre.getCse()));
//            extension.setInvoice(StatusConvertUtil.invoice(bre.getInvoice()));
//        } else if (typedData instanceof OceDO) {
//            OceDO oce = (OceDO) typedData;
//            OceBillDO oceBill = (OceBillDO) info;
//            BeanUtil.copyProperties(oce, sd);
//            BigDecimal anwo = oce.getTotal().subtract(oceBill.getMoney());
//            extension.setAmount(oce.getTotal());
//            extension.setAnwo(anwo);
//            extension.setNucleus(StatusConvertUtil.nucleus(oce.getNucleus()));
//            extension.setExamine(StatusConvertUtil.examine(oce.getExamine()));
//        }
//
//        sd.setExtension(extension);
//
//        return sd;
//    }
}
