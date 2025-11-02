package com.zeroone.star.capital.service.impl;

import cn.hutool.core.bean.BeanUtil;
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
import com.zeroone.star.project.vo.j3.capital.VerificationSheetDetailVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetAddVO;
import com.zeroone.star.project.vo.j3.capital.VerificationSheetModifyVO;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.capital.utils.StatusConvertUtil;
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
import java.util.*;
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
            BigDecimal total = BigDecimal.ZERO; // 单据金额
            BigDecimal amount = BigDecimal.ZERO; // 已核销金额
            BigDecimal anwo = BigDecimal.ZERO; // 未核销金额
            Date time = new Date();
            switch (mold) {
                case "imy": {
                    ImyDO imy = (ImyDO) data;
                    total = imy.getTotal();
                    time = imy.getTime();
                    String pid = imy.getId();
                    ImyBillDO imyBillDO = imyBillMapper.selectOne(
                            new QueryWrapper<ImyBillDO>().eq("pid", pid)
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
                            new QueryWrapper<OmyBillDO>().eq("pid", pid)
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
                            new QueryWrapper<SellBillDO>().eq("pid", pid)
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
                            new QueryWrapper<SreBillDO>().eq("pid", pid)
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
                            new QueryWrapper<IceBillDO>().eq("pid", pid)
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
                            new QueryWrapper<BuyBillDO>().eq("pid", pid)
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
                            new QueryWrapper<BreBillDO>().eq("pid", pid)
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
                            new QueryWrapper<OceBillDO>().eq("pid", pid)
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
        /*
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
        }*/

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
        // TODO
        //billDO.setUser("admin");
        // 1.2 添加到核销单主表
        billMapper.insert(billDO);
        // 1.3 获取核销单id
        String id = billDO.getId();
        for(VerificationSheetAddDetailDTO detail: vsAddDTO.getDetail()){
            // 2.添加到核销单详情表bill_info
            BillInfoDO billInfoDO = new BillInfoDO();
            billInfoDO.setBill(detail.getBill());
            billInfoDO.setMold(detail.getMold());
            billInfoDO.setMoney(detail.getMoney());
            billInfoDO.setPid(id);
            billInfoDO.setSource(detail.getSource());

            billInfoMapper.insert(billInfoDO);

            // 3.添加关联单据核销单，如bre_bill
            String mold = detail.getMold();

            switch (mold) {
                case "imy": {
                    ImyBillDO imyBillDO = new ImyBillDO();
                    imyBillDO.setPid(billInfoDO.getId());
                    imyBillDO.setType(detail.getBill());
                    imyBillDO.setSource(detail.getSource());
                    imyBillDO.setTime(detail.getTime());
                    imyBillDO.setMoney(detail.getMoney());
                    imyBillMapper.insert(imyBillDO);
                    break;
                }
                case "omy": {
                    OmyBillDO omyBillDO = new OmyBillDO();
                    omyBillDO.setPid(billInfoDO.getId());
                    omyBillDO.setType(detail.getBill());
                    omyBillDO.setSource(detail.getSource());
                    omyBillDO.setTime(detail.getTime());
                    omyBillDO.setMoney(detail.getMoney());
                    omyBillMapper.insert(omyBillDO);
                    break;
                }
                case "sell": {
                    SellBillDO sellBillDO = new SellBillDO();

                    sellBillDO.setPid(billInfoDO.getId());
                    sellBillDO.setType(detail.getBill());
                    sellBillDO.setSource(detail.getSource());
                    sellBillDO.setTime(detail.getTime());
                    sellBillDO.setMoney(detail.getMoney());
                    sellBillMapper.insert(sellBillDO);
                    break;
                }
                case "sre": {
                    SreBillDO sreBillDO = new SreBillDO();
                    sreBillDO.setPid(billInfoDO.getId());
                    sreBillDO.setType(detail.getBill());
                    sreBillDO.setSource(detail.getSource());
                    sreBillDO.setTime(detail.getTime());
                    sreBillDO.setMoney(detail.getMoney());
                    sreBillMapper.insert(sreBillDO);
                    break;
                }
                case "ice": {
                    IceBillDO iceBillDO = new IceBillDO();
                    iceBillDO.setPid(billInfoDO.getId());
                    iceBillDO.setType(detail.getBill());
                    iceBillDO.setSource(detail.getSource());
                    iceBillDO.setTime(detail.getTime());
                    iceBillDO.setMoney(detail.getMoney());
                    iceBillMapper.insert(iceBillDO);
                    break;
                }
                case "buy": {
                    BuyBillDO buyBillDO = new BuyBillDO();
                    buyBillDO.setPid(billInfoDO.getId());
                    buyBillDO.setType(detail.getBill());
                    buyBillDO.setSource(detail.getSource());
                    buyBillDO.setTime(detail.getTime());
                    buyBillDO.setMoney(detail.getMoney());
                    buyBillMapper.insert(buyBillDO);
                    break;
                }
                case "bre": {
                    BreBillDO breBillDO = new BreBillDO();
                    breBillDO.setPid(billInfoDO.getId());
                    breBillDO.setType(detail.getBill());
                    breBillDO.setSource(detail.getSource());
                    breBillDO.setTime(detail.getTime());
                    breBillDO.setMoney(detail.getMoney());
                    breBillMapper.insert(breBillDO);
                    break;
                }
                case "oce": {
                    OceBillDO oceBillDO = new OceBillDO();
                    oceBillDO.setPid(billInfoDO.getId());
                    oceBillDO.setType(detail.getBill());
                    oceBillDO.setSource(detail.getSource());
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
        String id = billDO.getId();
        for(VerificationSheetAddDetailDTO detail: vsModifyDTO.getDetail()){
            // 2.根据pid修改核销单详情表bill_info
            BillInfoDO billInfoDO = new BillInfoDO();
            billInfoDO.setBill(detail.getBill());
            billInfoDO.setMold(detail.getMold());
            billInfoDO.setMoney(detail.getMoney());
            billInfoDO.setPid(id);
            billInfoDO.setSource(detail.getSource());

            billInfoMapper.update(billInfoDO, new QueryWrapper<BillInfoDO>().eq("pid", id));

            // 3.修改关联单据核销单，如bre_bill
            String mold = detail.getMold();

            switch (mold) {
                case "imy": {
                    ImyBillDO imyBillDO = new ImyBillDO();
                    imyBillDO.setPid(billInfoDO.getId());
                    imyBillDO.setType(detail.getBill());
                    imyBillDO.setSource(detail.getSource());
                    imyBillDO.setTime(detail.getTime());
                    imyBillDO.setMoney(detail.getMoney());
                    imyBillMapper.update(imyBillDO, new QueryWrapper<ImyBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "omy": {
                    OmyBillDO omyBillDO = new OmyBillDO();
                    omyBillDO.setPid(billInfoDO.getId());
                    omyBillDO.setType(detail.getBill());
                    omyBillDO.setSource(detail.getSource());
                    omyBillDO.setTime(detail.getTime());
                    omyBillDO.setMoney(detail.getMoney());
                    omyBillMapper.update(omyBillDO, new QueryWrapper<OmyBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "sell": {
                    SellBillDO sellBillDO = new SellBillDO();

                    sellBillDO.setPid(billInfoDO.getId());
                    sellBillDO.setType(detail.getBill());
                    sellBillDO.setSource(detail.getSource());
                    sellBillDO.setTime(detail.getTime());
                    sellBillDO.setMoney(detail.getMoney());
                    sellBillMapper.update(sellBillDO, new QueryWrapper<SellBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "sre": {
                    SreBillDO sreBillDO = new SreBillDO();
                    sreBillDO.setPid(billInfoDO.getId());
                    sreBillDO.setType(detail.getBill());
                    sreBillDO.setSource(detail.getSource());
                    sreBillDO.setTime(detail.getTime());
                    sreBillDO.setMoney(detail.getMoney());
                    sreBillMapper.update(sreBillDO, new QueryWrapper<SreBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "ice": {
                    IceBillDO iceBillDO = new IceBillDO();
                    iceBillDO.setPid(billInfoDO.getId());
                    iceBillDO.setType(detail.getBill());
                    iceBillDO.setSource(detail.getSource());
                    iceBillDO.setTime(detail.getTime());
                    iceBillDO.setMoney(detail.getMoney());
                    iceBillMapper.update(iceBillDO, new QueryWrapper<IceBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "buy": {
                    BuyBillDO buyBillDO = new BuyBillDO();
                    buyBillDO.setPid(billInfoDO.getId());
                    buyBillDO.setType(detail.getBill());
                    buyBillDO.setSource(detail.getSource());
                    buyBillDO.setTime(detail.getTime());
                    buyBillDO.setMoney(detail.getMoney());
                    buyBillMapper.update(buyBillDO, new QueryWrapper<BuyBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "bre": {
                    BreBillDO breBillDO = new BreBillDO();
                    breBillDO.setPid(billInfoDO.getId());
                    breBillDO.setType(detail.getBill());
                    breBillDO.setSource(detail.getSource());
                    breBillDO.setTime(detail.getTime());
                    breBillDO.setMoney(detail.getMoney());
                    breBillMapper.update(breBillDO, new QueryWrapper<BreBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                case "oce": {
                    OceBillDO oceBillDO = new OceBillDO();
                    oceBillDO.setPid(billInfoDO.getId());
                    oceBillDO.setType(detail.getBill());
                    oceBillDO.setSource(detail.getSource());
                    oceBillDO.setTime(detail.getTime());
                    oceBillDO.setMoney(detail.getMoney());
                    oceBillMapper.update(oceBillDO, new QueryWrapper<OceBillDO>().eq("pid", billInfoDO.getSource()));
                    break;
                }
                default:
                    throw new IllegalArgumentException("不支持的单据类型：" + mold);
            }
        }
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
