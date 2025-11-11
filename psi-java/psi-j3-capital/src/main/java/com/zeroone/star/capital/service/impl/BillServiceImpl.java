package com.zeroone.star.capital.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.capital.DO.BillDO;
import com.zeroone.star.capital.mapper.BillMapper;
import com.zeroone.star.capital.service.IBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetBillWrittenDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationSheetPendingBillOffDTO;
import com.zeroone.star.project.query.j3.capital.VerificationBillWrittenQuery;
import com.zeroone.star.project.query.j3.capital.VerificationPendingBillQuery;
import com.zeroone.star.project.vo.JsonVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import com.zeroone.star.project.dto.j3.capital.VerificationOperationDTO;
import com.zeroone.star.project.dto.j3.capital.VerificationBatchDeleteDTO;
import com.zeroone.star.project.query.j3.capital.VerificationImportQuery;
import com.zeroone.star.project.vo.j3.capital.BatchOperateResultVO;
import com.zeroone.star.project.vo.j3.capital.ImportResultVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

/**
 * <p>
 * 核销单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
@SuppressWarnings("all")
public class BillServiceImpl extends ServiceImpl<BillMapper, BillDO> implements IBillService {


    @Resource
    private BillMapper billMapper;

    /**
     * 获取需要核销的单据列表
     * @param query 查询参数
     * @return 核销单列表
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @Transactional
    public JsonVO<PageDTO<VerificationSheetPendingBillOffDTO>> listPendingWriteOff(VerificationPendingBillQuery query) {
        try {
            log.info("需要核销的单据列表参数：{}", query);
            log.info(query.getData());
            //创建分页对象
            Page<VerificationSheetPendingBillOffDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
            //执行查询
            Page<VerificationSheetPendingBillOffDTO> resultPage = chooseType2(page, query);
            PageDTO<VerificationSheetPendingBillOffDTO> pageDTO = PageDTO.create(resultPage);
            log.info("查询结果：{}", pageDTO);
            return JsonVO.success(pageDTO);
        } catch (Exception e) {
            log.error("查询核销单列表异常：{}", e.getMessage());
            return JsonVO.fail(null);

        }
    }
    /**
     * 核销单操作（核销、反核销）
     * @param dto 操作参数，包含type和ids
     * @return 批量操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BatchOperateResultVO approve(VerificationOperationDTO dto) {
        List<String> ids = dto.getIds();
        String type = dto.getType();
        int totalCount = ids.size();
        List<String> failIds = new ArrayList<>();
        List<String> failReasons = new ArrayList<>();

        // 判断操作类型
        boolean isVerify = "VERIFY".equalsIgnoreCase(type);
        boolean isUnverify = "UNVERIFY".equalsIgnoreCase(type);
        
        if (!isVerify && !isUnverify) {
            throw new RuntimeException("操作类型错误，type只能是VERIFY（核销）或UNVERIFY（反核销）");
        }

        try {
            // 使用 MyBatis Plus 查询所有核销单的当前状态
            List<BillDO> bills = this.lambdaQuery()
                    .in(BillDO::getId, ids)
                    .list();
            
            Map<String, BillDO> billMap = new HashMap<>();
            for (BillDO bill : bills) {
                billMap.put(bill.getId(), bill);
            }

            // 检查每个核销单的状态并更新
            int successCount = 0;
            for (String id : ids) {
                BillDO bill = billMap.get(id);
                if (bill == null) {
                    failIds.add(id);
                    failReasons.add("核销单不存在");
                    continue;
                }

                if (isVerify) {
                    // 核销操作：只能核销未核销的单据
                    if (bill.getExamine() != null && bill.getExamine() == 1) {
                        failIds.add(id);
                        failReasons.add("该核销单已核销，无法重复核销");
                        continue;
                    }
                    // 使用 MyBatis Plus 更新
                    boolean updated = this.lambdaUpdate()
                            .eq(BillDO::getId, id)
                            .set(BillDO::getExamine, 1)
                            .update();
                    if (updated) {
                        successCount++;
                    }
                } else {
                    // 反核销操作：只能反核销已核销的单据
                    if (bill.getExamine() == null || bill.getExamine() == 0) {
                        failIds.add(id);
                        failReasons.add("该核销单未核销，无法反核销");
                        continue;
                    }
                    // 使用 MyBatis Plus 更新
                    boolean updated = this.lambdaUpdate()
                            .eq(BillDO::getId, id)
                            .set(BillDO::getExamine, 0)
                            .update();
                    if (updated) {
                        successCount++;
                    }
                }
            }

            return BatchOperateResultVO.builder()
                    .successCount(successCount)
                    .failCount(failIds.size())
                    .totalCount(totalCount)
                    .failIds(failIds)
                    .failReasons(failReasons)
                    .build();

        } catch (Exception e) {
            log.error("核销/反核销操作失败", e);
            throw new RuntimeException("核销/反核销操作失败: " + e.getMessage());
        }
    }

    /**
     * 选择核销单类型  对应   imy_bill  sell_bill  sre_bill  ice_bill
     * @param page 分页对象
     * @param query 查询参数
     * @author: 简单点
     * @date: 2025/10/19
     * @return 查询结果
     */
    private Page<VerificationSheetPendingBillOffDTO> chooseType2(Page<VerificationSheetPendingBillOffDTO> page,
                                                                 VerificationPendingBillQuery query){
        switch (query.getType2()){
            case 0:return billMapper.listPendingWriteOff00(page, query);
            case 1:return billMapper.listPendingWriteOff01(page, query);
            case 2:return billMapper.listPendingWriteOff02(page, query);
            case 3:return billMapper.listPendingWriteOff03(page, query);
        }
        return null;
    }

    /**
     * 查询核销单列表
     * @param query 查询参数
     * @return 查询结
     * @author: 简单点
     * @date: 2025/10/19
     */
    @Override
    @Transactional
    public JsonVO<PageDTO<VerificationSheetBillWrittenDTO>> listWrittenOff(VerificationBillWrittenQuery query) {
        try{
            log.info("查询核销单参数：{}", query);
            //创建分页对象
            Page<VerificationSheetBillWrittenDTO> page = new Page<>(query.getPageIndex(), query.getPageSize());
            //执行查询
            Page<VerificationSheetBillWrittenDTO> resultPage = billMapper.listWrittenOff(page, query);
            if(resultPage.getRecords()==null||resultPage.getRecords().size()==0){
                return JsonVO.fail(null);
            }
            PageDTO<VerificationSheetBillWrittenDTO> pageDTO = PageDTO.create(resultPage);
            log.info("查询结果；{}", pageDTO);
            return JsonVO.success(pageDTO);
        }catch (Exception e){
            log.error("查询核销单列表异常：{}", e.getMessage());
            return JsonVO.fail(null);
        }
    }



    /**
     * 批量删除核销单
     * @param dto 批量删除参数
     * @return 批量操作结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BatchOperateResultVO batchDelete(VerificationBatchDeleteDTO dto) {
        List<String> ids = dto.getIds();
        int totalCount = ids.size();
        List<String> failIds = new ArrayList<>();
        List<String> failReasons = new ArrayList<>();

        try {
            // 使用 MyBatis Plus 查询所有核销单的当前状态
            List<BillDO> bills = this.lambdaQuery()
                    .in(BillDO::getId, ids)
                    .list();
            
            Map<String, BillDO> billMap = new HashMap<>();
            for (BillDO bill : bills) {
                billMap.put(bill.getId(), bill);
            }

            // 检查每个核销单是否可以删除（只能删除未审核的）
            int successCount = 0;
            for (String id : ids) {
                BillDO bill = billMap.get(id);
                if (bill == null) {
                    failIds.add(id);
                    failReasons.add("核销单不存在");
                    continue;
                }

                if (bill.getExamine() != null && bill.getExamine() == 1) {
                    failIds.add(id);
                    failReasons.add("已审核的核销单不能删除");
                    continue;
                }
                
                // 使用 MyBatis Plus 删除
                boolean deleted = this.lambdaUpdate()
                        .eq(BillDO::getId, id)
                        .eq(BillDO::getExamine, 0)
                        .remove();
                if (deleted) {
                    successCount++;
                }
            }

            return BatchOperateResultVO.builder()
                    .successCount(successCount)
                    .failCount(failIds.size())
                    .totalCount(totalCount)
                    .failIds(failIds)
                    .failReasons(failReasons)
                    .build();

        } catch (Exception e) {
            log.error("批量删除核销单失败", e);
            throw new RuntimeException("批量删除核销单失败: " + e.getMessage());
        }
    }

    /**
     * 导入核销单数据
     * @param file 上传的Excel文件
     * @param query 导入查询参数
     * @return 导入结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ImportResultVO importData(MultipartFile file, VerificationImportQuery query) {
        long startTime = System.currentTimeMillis();
        List<Integer> failRows = new ArrayList<>();
        List<String> failReasons = new ArrayList<>();
        int successCount = 0;
        int totalCount = 0;

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            totalCount = sheet.getLastRowNum(); // 不包括表头

            // 跳过表头，从第二行开始
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                try {
                    BillDO bill = parseBillFromRow(row, query);
                    
                    // 检查是否覆盖已有数据
                    if (query.getOverwrite() != null && query.getOverwrite()) {
                        // 根据编号查询是否存在
                        BillDO existingBill = this.lambdaQuery()
                                .eq(BillDO::getNumber, bill.getNumber())
                                .one();
                        if (existingBill != null) {
                            bill.setId(existingBill.getId());
                            this.updateById(bill);
                        } else {
                            this.save(bill);
                        }
                    } else {
                        this.save(bill);
                    }
                    successCount++;

                } catch (Exception e) {
                    log.error("导入第{}行数据失败: {}", i + 1, e.getMessage());
                    failRows.add(i + 1);
                    failReasons.add(e.getMessage());

                    // 如果不跳过错误，则抛出异常回滚
                    if (query.getSkipError() == null || !query.getSkipError()) {
                        throw new RuntimeException("导入第" + (i + 1) + "行失败: " + e.getMessage());
                    }
                }
            }

            long duration = System.currentTimeMillis() - startTime;

            return ImportResultVO.builder()
                    .successCount(successCount)
                    .failCount(failRows.size())
                    .totalCount(totalCount)
                    .failRows(failRows)
                    .failReasons(failReasons)
                    .duration(duration)
                    .build();

        } catch (Exception e) {
            log.error("导入核销单数据失败", e);
            throw new RuntimeException("导入核销单数据失败: " + e.getMessage());
        }
    }

    /**
     * 从Excel行解析核销单数据
     * @param row Excel行
     * @param query 导入查询参数
     * @return 核销单对象
     */
    private BillDO parseBillFromRow(Row row, VerificationImportQuery query) {
        BillDO bill = new BillDO();
        
        try {
            // 生成ID
            bill.setId(UUID.randomUUID().toString().replace("-", ""));
            
            // 设置所属组织
            bill.setFrame(query.getFrame() != null ? query.getFrame() : "0");
            
            // 解析Excel列数据（根据实际Excel模板调整列索引）
            // 列0: 单据编号
            bill.setNumber(getCellValueAsString(row.getCell(0)));
            
            // 列1: 客户
            bill.setCustomer(getCellValueAsString(row.getCell(1)));
            
            // 列2: 供应商
            bill.setSupplier(getCellValueAsString(row.getCell(2)));
            
            // 列3: 单据时间
            Cell timeCell = row.getCell(3);
            if (timeCell != null && timeCell.getCellType() == CellType.NUMERIC) {
                Date date = DateUtil.getJavaDate(timeCell.getNumericCellValue());
                bill.setTime(LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()));
            }
            
            // 列4: 核销类型
            Cell typeCell = row.getCell(4);
            if (typeCell != null) {
                bill.setType((int) typeCell.getNumericCellValue());
            }
            
            // 列5: 总核金额
            Cell pmyCell = row.getCell(5);
            if (pmyCell != null) {
                bill.setPmy(new BigDecimal(pmyCell.getNumericCellValue()));
            }
            
            // 列6: 总销金额
            Cell smpCell = row.getCell(6);
            if (smpCell != null) {
                bill.setSmp(new BigDecimal(smpCell.getNumericCellValue()));
            }
            
            // 列7: 关联人员
            bill.setPeople(getCellValueAsString(row.getCell(7)));
            
            // 列8: 备注信息
            bill.setData(getCellValueAsString(row.getCell(8)));
            
            // 设置默认值
            bill.setExamine(0); // 默认未审核
            bill.setUser("import"); // 默认导入用户
            
            return bill;
            
        } catch (Exception e) {
            throw new RuntimeException("解析Excel行数据失败: " + e.getMessage());
        }
    }

    /**
     * 获取单元格值为字符串
     * @param cell 单元格
     * @return 字符串值
     */
    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return null;
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return null;
        }
    }
}
