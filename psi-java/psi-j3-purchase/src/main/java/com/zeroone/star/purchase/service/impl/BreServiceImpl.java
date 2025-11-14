package com.zeroone.star.purchase.service.impl;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.components.user.UserHolder;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnBreAuditDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.*;
import com.zeroone.star.purchase.excel.PurchaseReturnExportExcel;
import com.zeroone.star.purchase.excel.PurchaseReturnImportExcel;
import com.zeroone.star.purchase.mapper.BreMapper;
import com.zeroone.star.purchase.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.SneakyThrows;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 采购退货单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
public class BreServiceImpl extends ServiceImpl<BreMapper, BreDO> implements IBreService {

    @Autowired
    BreMapper breMapper;

    @Autowired
    IBreInfoService breInfoService;

    @Autowired
    IRoomService roomService;

    @Autowired
    IBatchService batchService;

    @Autowired
    IAccountService accountService;

    @Autowired
    IPeopleService peopleService;

    @Autowired
    ISupplierService supplierService;

    @Autowired
    IGoodsService goodsService;

    @Autowired
    IWarehouseService warehouseService;

    @Autowired
    IFrameService frameService;

    @Autowired
    IUserService userService;

    @Autowired(required = false)
    private UserHolder userHolder;

    @Resource
    EasyExcelComponent excel;

    /**
     * @param purchaseReturnBreAuditDTO 采购退货单审核DTO
     * @return 审核结果
     * @author 斗气化码
     * 批量审核/反审核
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonVO<String> approve(PurchaseReturnBreAuditDTO purchaseReturnBreAuditDTO) {
        // 获取审核列表
        List<String> ids = purchaseReturnBreAuditDTO.getIds();
        // 获取审核类型
        int type = purchaseReturnBreAuditDTO.getType();
        // 影响行数
        int row = 0;


        for (String id : ids) {

            // 获取当前采购退货单实体
            BreDO breDO = breMapper.selectById(id);
            // 获取当前审核状态
            Integer examine = breDO.getExamine();
            // 若当前审核状态和审核类型一致则无需操作
            if (examine.equals(type)) {
                continue;
            }

            // 获取采购退货单详情列表
            QueryWrapper<BreInfoDO> breInfoWrapper = new QueryWrapper<>();
            breInfoWrapper.eq("pid", id);
            List<BreInfoDO> breInfoDOList = breInfoService.list(breInfoWrapper);

            // 记录商品行数
            int i = 0;

            for (BreInfoDO breInfoDO : breInfoDOList) {
                i++;

                String goods = breInfoDO.getGoods();    //商品id
                String warehouse = breInfoDO.getWarehouse();    // 仓库id
                String attr = breInfoDO.getAttr();      //辅助属性
                BigDecimal nums = breInfoDO.getNums();  //数量
                String batch = breInfoDO.getBatch();    //批次号
                String mfd = breInfoDO.getMfd();        //生产日期

                // 根据仓库id、商品id和辅助属性查询库存信息
                QueryWrapper<RoomDO> roomWrapper = new QueryWrapper<>();
                roomWrapper.eq("warehouse", warehouse)
                        .eq("goods", goods)
                        .eq("attr", attr);
                RoomDO roomDO = roomService.getOne(roomWrapper);

                // 根据批次号、商品id和生产日期查询批次信息
                QueryWrapper<BatchDO> batchWrapper = new QueryWrapper<>();
                batchWrapper.eq("number", batch)
                        .eq("goods", goods)
                        .eq("time", mfd);
                BatchDO batchDO = batchService.getOne(batchWrapper);

                // 审核
                if (type == 1) {
                    // 批次商品
                    if (StringUtils.isNotBlank(batch)) {
                        // 没有该批次信息
                        if (batchDO == null) {
                            return JsonVO.fail("审核单据[ " + breDO.getNumber() + " ]失败,原因:第" + i + "行批次信息无效!");
                        } else {
                            // 退货数量大于批次库存
                            if (nums.compareTo(batchDO.getNums()) > 0) {
                                return JsonVO.fail("审核单据[ " + breDO.getNumber() + " ]失败,原因:第" + i + "行批次库存不足!");
                            }
                        }
                    } else { //非批次商品
                        // 仓储信息不存在
                        if (roomDO == null) {
                            return JsonVO.fail("审核单据[ " + breDO.getNumber() + " ]失败,原因:第" + i + "行仓储信息不存在!");
                        }

                        // 退货数量大于库存数量
                        if (nums.compareTo(roomDO.getNums()) > 0) {
                            return JsonVO.fail("审核单据[ " + breDO.getNumber() + " ]失败,原因:第" + i + "行仓储库存不足!");
                        }
                    }
                }   //审核通过

                // 修改库存
                if (type == 1) {
                    // 审核，库存减少
                    roomDO.setNums(roomDO.getNums().subtract(nums));
                } else {
                    // 反审核，库存增加
                    roomDO.setNums(roomDO.getNums().add(nums));
                }
                if (!roomService.updateById(roomDO)) {
                    return JsonVO.fail("由单据[ " + breDO.getNumber() + " ]修改库存失败");
                }

                // 修改批次库存
                if (StringUtils.isNotBlank(batch)) {
                    if (type == 1) {
                        // 审核，库存减少
                        batchDO.setNums(batchDO.getNums().subtract(nums));
                    } else {
                        // 反审核，库存增加
                        batchDO.setNums(batchDO.getNums().add(nums));
                    }
                    if (!batchService.updateById(batchDO)) {
                        return JsonVO.fail("由单据[ " + breDO.getNumber() + " ]修改批次库存失败");
                    }
                }
            }

            // 修改资金账户
            BigDecimal money = breDO.getMoney();    //金额
            String account = breDO.getAccount();    //账户id
            QueryWrapper<AccountDO> accountWrapper = new QueryWrapper<>();
            // 根据账户id查询账户余额
            accountWrapper.select("id", "balance").eq("id", account);
            AccountDO accountDO = accountService.getOne(accountWrapper);
            if (type == 1) {
                // 审核，资金增加
                accountDO.setBalance(accountDO.getBalance().add(money));
            } else {
                // 反审核，资金减少
                accountDO.setBalance(accountDO.getBalance().subtract(money));
            }
            if (!accountService.updateById(accountDO)) {
                return JsonVO.fail("由单据[ " + breDO.getNumber() + " ]修改资金账户失败");
            }

            // 修改审核状态
            BreDO updateExamineType = new BreDO();
            updateExamineType.setId(id);
            updateExamineType.setExamine(type);
            if (breMapper.updateById(updateExamineType) == 0) {
                return JsonVO.fail("修改单据[ " + breDO.getNumber() + " ]审核状态失败");
            }

            // 影响行数增加
            row++;
        }

        // 影响行数为0
        if (row == 0) {
            return JsonVO.fail("无可操作单据！");
        } else {
            if (type == 1) {
                return JsonVO.success("审核成功");
            } else {
                return JsonVO.success("反审核成功");
            }
        }
    }

    /**
     * @param file 导入文件
     * @return 导入结果
     * @author 斗气化码
     * 导入数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonVO<String> importData(MultipartFile file) {
        try {
            // 读取Excel数据
            List<PurchaseReturnImportExcel> importList = EasyExcel.read(file.getInputStream())
                    .head(PurchaseReturnImportExcel.class)
                    .sheet()
                    .headRowNumber(2) // 从第3行开始读取（跳过前两行表头）
                    .doReadSync();

            // 数据校验和处理
            // 获取文件名
            String filename = file.getOriginalFilename();
            // 检查单据资料部分
            // 获取第一行数据
            PurchaseReturnImportExcel first = importList.get(0);
            //供应商
            String supplier = first.getSupplier();
            SupplierDO supplierDO = supplierService.getOne(new QueryWrapper<SupplierDO>().select("id").eq("name", supplier));
            if (supplierDO == null) {
                return JsonVO.fail("[ " + filename + " ]供应商[ " + supplier + " ]未匹配!");
            }
            //单据日期
            String time = first.getTime();
            if (time == null) {
                return JsonVO.fail("[ " + filename + " ]单据日期不可为空!");
            }
            //单据编号
            String number = first.getNumber();
            if (first.getNumber() == null) {
                return JsonVO.fail("[ " + filename + " ]单据编号不可为空!");
            }
            long breCount = breMapper.selectCount(new QueryWrapper<BreDO>().eq("number", number));
            if (breCount != 0) {
                return JsonVO.fail("[ " + filename + " ]单据编号重复!");
            }
            //实际金额
            BigDecimal actual = first.getActual();
            if (actual == null) {
                return JsonVO.fail("[ " + filename + " ]实际金额不可为空!");
            }
            //实收金额
            BigDecimal money = first.getMoney();
            if (money == null) {
                return JsonVO.fail("[ " + filename + " ]实收金额不可为空!");
            }
            //结算账户
            String account = first.getAccount();
            AccountDO accountDO = accountService.getOne(new QueryWrapper<AccountDO>().select("id").eq("name", account));
            if (accountDO == null) {
                return JsonVO.fail("[ " + filename + " ]结算账户[ " + account + " ]不正确!");
            }
            //关联人员
            String people = first.getPeople();
            PeopleDO peopleDO = new PeopleDO();
            if (people != null) {
                peopleDO = peopleService.getOne(new QueryWrapper<PeopleDO>().select("id").eq("name", people));
                if (peopleDO == null) {
                    return JsonVO.fail("[ " + filename + " ]关联人员[ " + people + " ]未匹配!");
                }
            }
            // 检查商品资料部分
            int i = 0; //记录行数
            BigDecimal total = new BigDecimal("0"); //记录单据金额
            for (PurchaseReturnImportExcel line : importList) {
                i++;
                //商品名称
                String goods = line.getGoods();
                GoodsDO goodsDO = goodsService.getOne(new QueryWrapper<GoodsDO>().select("id").eq("name", goods));
                if (goodsDO == null) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行商品名称[ " + goods + " ]未匹配!");
                }
                line.setGoods(goodsDO.getId()); //将商品名称更新为商品id方便后续导入
                //仓库
                String warehouse = line.getGoods();
                WarehouseDO warehouseDO = warehouseService.getOne(new QueryWrapper<WarehouseDO>().select("id").eq("name", warehouse));
                if (warehouseDO == null) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行仓库[ " + warehouse + " ]未匹配!");
                }
                line.setWarehouse(warehouseDO.getId()); //将仓库名称更新为仓库id方便后续导入
                //单价
                BigDecimal price = line.getPrice();
                if (price == null || price.compareTo(new BigDecimal("0")) < 0) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行单价不正确!");
                }
                //数量
                BigDecimal nums = line.getNums();
                if (nums == null || nums.compareTo(new BigDecimal("0")) < 0) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行数量不正确!");
                }
                //折扣率
                BigDecimal discount = line.getDiscount();
                if (discount == null) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行折扣率不可为空!");
                }
                if (discount.compareTo(new BigDecimal("0")) < 0 || discount.compareTo(new BigDecimal("100")) > 0) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行折扣率不正确!");
                }
                //税率
                BigDecimal tax = line.getTax();
                if (tax == null) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行税率不可为空!");
                }
                if (tax.compareTo(new BigDecimal("0")) < 0 || tax.compareTo(new BigDecimal("100")) > 0) {
                    return JsonVO.fail("[ " + filename + " ]模板文件第" + i + "行税率不正确!");
                }
                //折扣额
                BigDecimal dsc = price.multiply(nums).multiply(discount).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
                line.setDsc(dsc);
                //金额
                BigDecimal total_goods = price.multiply(nums).subtract(dsc);
                line.setTotal_goods(total_goods);
                //税额
                BigDecimal tat = total_goods.multiply(tax).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
                line.setTat(tat);
                //价税合计
                BigDecimal tpt = total_goods.add(tat);
                line.setTpt(tpt);
                //更新单据金额
                total = total.add(tpt);
            }
            //实际金额
            if (actual.compareTo(total) > 0) {
                return JsonVO.fail("[ " + filename + " ]实际金额不可大于单据金额[ " + total + " ]!");
            }
            //实收金额
            if (money.compareTo(actual) > 0) {
                return JsonVO.fail("[ " + filename + " ]实收金额不可大于实际金额[ " + actual + " ]!");
            }

            //导入采购退货单
            BreDO importBre = new BreDO();
            importBre.setFrame("sy0");
            importBre.setSupplier(supplierDO.getId());
            importBre.setTime(time);
            importBre.setNumber(number);
            importBre.setTotal(total);
            importBre.setActual(actual);
            importBre.setMoney(money);
            importBre.setAccount(accountDO.getId());
            if (peopleDO != null) {
                importBre.setPeople(peopleDO.getId());
            }
            importBre.setLogistics(first.getLogistics());
            importBre.setData(first.getData());
            importBre.setExamine(0);
            importBre.setNucleus(0);
            importBre.setCse(0);
            importBre.setInvoice(0);
            importBre.setCheck(0);
            importBre.setUser(userHolder.getCurrentUser().getId()); //获取当前用户id
            breMapper.insert(importBre);
            //获取自动生成的id
            String id = importBre.getId();

            //导入采购退货单详情
            for (PurchaseReturnImportExcel line : importList) {
                BreInfoDO importBreInfo = new BreInfoDO();
                importBreInfo.setPid(id);
                importBreInfo.setGoods(line.getGoods());
                importBreInfo.setAttr(line.getAttr());
                importBreInfo.setUnit(line.getUnit());
                importBreInfo.setWarehouse(line.getWarehouse());
                importBreInfo.setBatch(line.getBatch());
                importBreInfo.setMfd(line.getMfd());
                importBreInfo.setPrice(line.getPrice());
                importBreInfo.setNums(line.getNums());
                importBreInfo.setSerial(line.getSerial());
                importBreInfo.setDiscount(line.getDiscount());
                importBreInfo.setDsc(line.getDsc());
                importBreInfo.setTotal(line.getTotal_goods());
                importBreInfo.setTax(line.getTax());
                importBreInfo.setTat(line.getTat());
                importBreInfo.setTpt(line.getTpt());
                importBreInfo.setData(line.getData());
                breInfoService.save(importBreInfo);
            }
            return JsonVO.success("");
        } catch (IOException e) {
            log.error("文件读取失败", e);
            return JsonVO.fail("文件读取失败：" + e.getMessage());
        } catch (Exception e) {
            log.error("导入数据异常", e);
            return JsonVO.fail("导入数据异常：" + e.getMessage());
        }
    }

    /**
     * @param ids 导出采购退货单简单报表id
     * @return 带有导出报表信息的响应实体
     * @author 斗气化码
     * 导出简单报表
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportBre(List<String> ids) {
        List<PurchaseReturnExportExcel> exportList = new ArrayList<>();
        //统计总数
        int nums = 0;
        //统计总单据金额
        BigDecimal total = new BigDecimal("0");
        //统计总实际金额
        BigDecimal actual = new BigDecimal("0");
        //统计总单据收款
        BigDecimal money = new BigDecimal("0");
        //统计总核销金额
        BigDecimal cancel = new BigDecimal("0");
        //统计总单据费用
        BigDecimal cost = new BigDecimal("0");
        for (String id : ids) {
            //通过id获得BreDO实体
            BreDO breDO = breMapper.selectById(id);
            //添加到列表中
            PurchaseReturnExportExcel line = new PurchaseReturnExportExcel();
            //所属组织
            FrameDO frameDO = frameService.getById(breDO.getFrame());
            if (frameDO != null) {
                line.setFrame(frameDO.getName());
            }
            //供应商
            line.setSupplier(supplierService.getById(breDO.getSupplier()).getName());
            //单据时间
            line.setTime(breDO.getTime());
            //单据编号
            line.setNumber(breDO.getNumber());
            //单据金额
            line.setTotal(breDO.getTotal().toString());
            //实际金额
            line.setActual(breDO.getActual().toString());
            //单据收款
            line.setMoney(breDO.getMoney().toString());
            //核销金额
            if (breDO.getNucleus() == 2) { //已核销
                line.setCancel(breDO.getMoney().toString());
            } else { //未核销
                line.setCancel("0");
            }
            //单据费用
            line.setCost(breDO.getCost().toString());
            //关联人员
            if (breDO.getPeople() != null) {
                PeopleDO peopleDO = peopleService.getById(breDO.getPeople());
                if (peopleDO != null)
                    line.setPeople(peopleDO.getName());
            }
            //审核状态
            switch (breDO.getExamine()) {
                case 0:
                    line.setExamine("未审核");
                    break;
                case 1:
                    line.setExamine("已审核");
                    break;
            }
            //核销状态
            switch (breDO.getNucleus()) {
                case 0:
                    line.setNucleus("未核销");
                    break;
                case 1:
                    line.setNucleus("部分核销");
                    break;
                case 2:
                    line.setNucleus("已核销");
                    break;
            }
            //费用状态
            switch (breDO.getCse()) {
                case 0:
                    line.setCse("未结算");
                    break;
                case 1:
                    line.setCse("部分结算");
                    break;
                case 2:
                    line.setCse("已结算");
                    break;
                case 3:
                    line.setCse("无需结算");
                    break;
            }
            //发票状态
            switch (breDO.getInvoice()) {
                case 0:
                    line.setInvoice("未开票");
                    break;
                case 1:
                    line.setInvoice("部分开票");
                    break;
                case 2:
                    line.setInvoice("已开票");
                    break;
                case 3:
                    line.setInvoice("无需开票");
                    break;
            }
            //核对状态
            switch (breDO.getCheck()) {
                case 0:
                    line.setCheck("未核对");
                    break;
                case 1:
                    line.setCheck("已核对");
                    break;
            }
            //制单人
            UserDO userDO = userService.getById(breDO.getUser());
            if (userDO != null) {
                line.setUser(userDO.getName());
            } else {
                line.setUser("默认");
            }
            //备注信息
            line.setData(breDO.getData());
            exportList.add(line);
            //更新总计信息
            nums++;
            total = total.add(breDO.getTotal());
            //统计总实际金额
            actual = actual.add(breDO.getActual());
            //统计总单据收款
            money = money.add(breDO.getMoney());
            //统计总核销金额
            if (breDO.getNucleus() == 2) {
                cancel = cancel.add(breDO.getMoney());
            }
            //统计总单据费用
            cost = cost.add(breDO.getCost());
        }

        //添加总计信息
        PurchaseReturnExportExcel totalLine = new PurchaseReturnExportExcel();
        totalLine.setFrame("总数:" + nums);
        totalLine.setSupplier("总单据金额:" + total);
        totalLine.setTime("总实际金额:" + actual);
        totalLine.setNumber("总单据收款:" + money);
        totalLine.setTotal("总核销金额:" + cancel);
        totalLine.setActual("总单据费用:" + cost);

        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        excel.export("采购退货单列表", out, PurchaseReturnExportExcel.class, exportList);
        // 响应到前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "采购退货单列表.xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
        out.close();
        return res;
    }

    /**
     * @param ids 导出采购退货单详细报表id
     * @return 带有导出详细报表信息的响应实体
     * @author 斗气化码
     * 导出详细报表
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportBreInfo(List<String> ids) {
        // 创建zip输出流
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ZipOutputStream zos = new ZipOutputStream(baos);

        // 定义输出流用于生成Excel
        ByteArrayOutputStream excelOut = new ByteArrayOutputStream();

        for (String id : ids) {
            // 获取BreDO
            BreDO breDO = breMapper.selectById(id);

            // 表头
            List<List<String>> excelHead = new ArrayList<>();
            // 第一行：合并A1到A11为"采购退货单"
            for (int i = 0; i < 11; i++) {
                excelHead.add(Collections.singletonList("采购退货单"));
            }

            // 表体
            List<List<Object>> excelBody = new ArrayList<>();

            // 第二行：供应商信息
            List<Object> row2 = new ArrayList<>();

            row2.add("供应商:" + supplierService.getById(breDO.getSupplier()).getName()); //A2,由供应商id获取供应商名称
            row2.add("单据日期:" + breDO.getTime());  // B2
            row2.add("单据编号:" + breDO.getNumber());  // C2
            for (int i = 3; i < 11; i++) {
                row2.add("");  // D2-K2为空
            }
            excelBody.add(row2);

            // 第三行数据：采购退货单详情表头
            List<Object> row3 = new ArrayList<>();
            row3.add("商品名称");   // A3
            row3.add("规格型号");   // B3
            row3.add("辅助属性");   // C3
            row3.add("单位");      // D3
            row3.add("仓库");      // E3
            row3.add("单价");      // F3
            row3.add("数量");      // G3
            row3.add("折扣率");    // H3
            row3.add("折扣额");    // I3
            row3.add("金额");      // J3
            row3.add("备注信息");   // K3
            excelBody.add(row3);

            // 商品明细行
            List<BreInfoDO> breInfoDOList = breInfoService.list(new QueryWrapper<BreInfoDO>().eq("pid", id));
            for (BreInfoDO breInfoDO : breInfoDOList) {
                List<Object> breInfoRow = new ArrayList<>();
                breInfoRow.add(goodsService.getById(breInfoDO.getGoods()).getName()); //由商品id获取商品名称
                breInfoRow.add(null); //规格型号
                breInfoRow.add(breInfoDO.getAttr()); //辅助属性
                breInfoRow.add(breInfoDO.getUnit()); //单位
                breInfoRow.add(warehouseService.getById(breInfoDO.getWarehouse()).getName()); //由仓库id获取仓库名称
                breInfoRow.add(breInfoDO.getPrice()); //单价
                breInfoRow.add(breInfoDO.getNums()); //数量
                breInfoRow.add(breInfoDO.getDiscount()); //折扣率
                breInfoRow.add(breInfoDO.getDsc()); //折扣额
                breInfoRow.add(breInfoDO.getTotal()); //金额
                breInfoRow.add(breInfoDO.getData()); //备注信息
                excelBody.add(breInfoRow);
            }

            // 底部汇总信息行
            List<Object> summaryRow = new ArrayList<>();
            summaryRow.add("单据金额:" + breDO.getTotal()); // A列
            summaryRow.add("单据费用:" + breDO.getCost()); // B列
            summaryRow.add("实际金额:" + breDO.getActual()); // C列
            // D列
            if (breDO.getNucleus() == 2) {
                summaryRow.add("核销金额:" + breDO.getMoney());
            } else {
                summaryRow.add("核销金额:0");
            }
            summaryRow.add("结算账户:" + accountService.getById(breDO.getAccount()).getName()); // E列
            summaryRow.add("发票信息:" + breDO.getInvoice()); // F列
            // G列
            if (breDO.getPeople() != null) {
                PeopleDO peopleDO = peopleService.getById(breDO.getPeople());
                if (peopleDO != null) {
                    summaryRow.add("关联人员:" + peopleDO.getName());
                } else {
                    summaryRow.add("关联人员:");
                }
            } else {
                summaryRow.add("关联人员:");
            }
            summaryRow.add("物流信息:" + breDO.getLogistics()); // H列
            summaryRow.add("备注信息:" + breDO.getData()); // I列
            summaryRow.add(""); // J列空
            summaryRow.add(""); // K列空
            excelBody.add(summaryRow);

            // 生成Excel
            EasyExcel.write(excelOut)
                    .head(excelHead)  // 手动指定表头
                    .sheet("采购退货单详情")
                    .doWrite(excelBody);

            // 添加到ZIP
            String filename = breDO.getNumber() + ".xlsx";
            ZipEntry entry = new ZipEntry(filename);
            zos.putNextEntry(entry);
            zos.write(excelOut.toByteArray());
            zos.closeEntry();
        }
        excelOut.close();
        zos.finish();

        // 设置响应头
        HttpHeaders headers = new HttpHeaders();
        String zipName = "采购退货单_" + Instant.now().getEpochSecond() + ".zip";
        // 设置文件名编码方式
        String encodedFilename = URLEncoder.encode(zipName, StandardCharsets.UTF_8.toString())
                .replaceAll("\\+", "%20");  // 将+号替换为%20
        headers.setContentDispositionFormData("attachment", encodedFilename);
        headers.setContentType(MediaType.valueOf("application/zip"));
        ResponseEntity<byte[]> res = new ResponseEntity<>(baos.toByteArray(), headers, HttpStatus.OK);
        baos.close();
        return res;
    }
}
