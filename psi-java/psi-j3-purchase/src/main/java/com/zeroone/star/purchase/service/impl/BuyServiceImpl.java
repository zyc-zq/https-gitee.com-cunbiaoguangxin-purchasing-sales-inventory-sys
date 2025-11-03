package com.zeroone.star.purchase.service.impl;

import com.alibaba.excel.EasyExcel;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BuyDO;
import com.zeroone.star.purchase.DO.BuyInfoDO;
import com.zeroone.star.purchase.excel.BuySimpleExcel;
import com.zeroone.star.purchase.excel.BuyInfoSimpleExcel;
import com.zeroone.star.purchase.mapper.BuyInfoMapper;
import com.zeroone.star.purchase.mapper.BuyMapper;
import com.zeroone.star.purchase.service.IBuyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.Pattern;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 采购单 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@Slf4j
public class BuyServiceImpl extends ServiceImpl<BuyMapper, BuyDO> implements IBuyService {

    @Resource
    private BuyMapper buyMapper;
    @Resource
    private MsPurchaseMapper msPurchaseMapper;
    @Resource
    private EasyExcelComponent excelComponent;
    @Resource
    private BuyInfoMapper buyInfoMapper;

    /**
     * 导出采购单simple报表
     * author: 小阳
     */
    public void exportPurchaseNoteStreaming(List<String> ids, ByteArrayOutputStream baos) {
        // 1. 查数据库获取DO数据
        List<BuyDO> buyDOS = buyMapper.selectBatchIds(ids);
        // 2. 把DO转为Excel数据
        List<BuySimpleExcel> buySimpleExcels = msPurchaseMapper.buysToBuyExcels(buyDOS);
        // 3. TODO 远程调用bill服务查询核销金额，补充到excel数据中
        // 4. 调用组件把数据写到输出流中
        try {
            excelComponent.export("采购单报表", baos, BuySimpleExcel.class, buySimpleExcels);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * 导出采购单detail报表
     * author: 小阳
     */
    public void exportPurchaseNoteDetailStreaming(List<String> ids, ByteArrayOutputStream baos) {
        // 1. 查数据库获取DO数据
        List<BuyInfoDO> buyInfoDOS = buyInfoMapper.selectBatchIds(ids);
        // 2. 把DO转为Excel数据
        List<BuyInfoSimpleExcel> buyInfoSimpleExcels = msPurchaseMapper.buyInfosToBuyInfoExcels(buyInfoDOS);
        // 3. TODO 远程调用good服务查询商品名称，补充到excel数据中
        // 4. 调用组件把数据写到输出流中
        try (ZipOutputStream zos = new ZipOutputStream(baos)) {
            int idx = 1;
            for (BuyInfoSimpleExcel excelItem : buyInfoSimpleExcels) {
                // 构造每个 entry 的名字（可按需改为采购单号或 id）
                String pid = excelItem.getPid();
                String entryName = String.format("采购单-%s-%02d.xlsx",
                        pid == null ? String.valueOf(idx) : pid,
                        idx);

                // 把单个 Excel 写到内存流
                try (ByteArrayOutputStream singleExcelBaos = new ByteArrayOutputStream()) {
                    EasyExcel.write(singleExcelBaos, BuyInfoSimpleExcel.class)
                            .sheet("采购单"+ pid +"详情")
                            .doWrite(Collections.singletonList(excelItem));
                    byte[] excelBytes = singleExcelBaos.toByteArray();

                    // 写入 zip entry
                    ZipEntry zipEntry = new ZipEntry(entryName);
                    zos.putNextEntry(zipEntry);
                    zos.write(excelBytes);
                    zos.closeEntry();
                }

                idx++;
            }
            // finish 不一定必须，但显式调用更清晰
            zos.finish();
        } catch (IOException e) {
            throw new RuntimeException("导出 detail zip 失败", e);
        }
    }

    /**
     * 导入采购单
     * @param excelFile
     * author: 小阳
     */

    public JsonVO<String> importPurchaseNote(MultipartFile excelFile) {
        // 1. 解析excel，到List集合中

        return null;
    }
}
