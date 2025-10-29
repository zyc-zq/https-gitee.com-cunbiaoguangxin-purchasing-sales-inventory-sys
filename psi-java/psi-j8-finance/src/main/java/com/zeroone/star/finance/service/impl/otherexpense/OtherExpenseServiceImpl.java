package com.zeroone.star.finance.service.impl.otherexpense;

import cn.hutool.core.date.DateTime;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelReader;
import com.alibaba.excel.read.listener.PageReadListener;
import com.alibaba.excel.read.metadata.ReadSheet;
import com.alibaba.fastjson.JSON;
import com.zeroone.star.finance.entity.*;
import com.zeroone.star.finance.mapper.*;
import com.zeroone.star.finance.service.otherexpense.OtherExpenseService;
import com.zeroone.star.project.components.easyexcel.*;
import com.zeroone.star.project.components.pdf.PdfComponent;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OceBillDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseExcelDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.vo.JsonVO;
import lombok.SneakyThrows;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * <p>
 * 资金详情 服务实现类
 * </p>
 *
 * @author awei
 * @since 2025-10-21
 */
@Service
public class OtherExpenseServiceImpl implements OtherExpenseService {
    @Resource
    private EasyExcelComponent easyExcel;

    @Resource
    private PdfComponent pdfComponent;


    @Resource
    private OceMapper oceMapper;

    @Resource
    private OceInfoMapper oceInfoMapper;

    @Resource
    private OceBillMapper oceBillMapper;

    @Override
    @SneakyThrows
    public ResponseEntity<byte[]> export(String date) {
        //处理数据
        List<OceBillDTO> oceBillDTOS = JSON.parseArray(date, OceBillDTO.class);
        // 定义输出流
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        // 生成Excel
        easyExcel.export("用户信息", out, OceBillDTO.class, oceBillDTOS);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }

    @Override
    @SneakyThrows
    public ResponseEntity<byte[]> exportDetail(String date) {
        List<String> files = new ArrayList<>();
        String desktopPath = null;
        //处理数据
        List<OtherExpenseExcelDTO> otherExpenseExcelDTOS = JSON.parseArray(date, OtherExpenseExcelDTO.class);
        if (!otherExpenseExcelDTOS.isEmpty()) {
            for (OtherExpenseExcelDTO otherExpenseExcelDTO : otherExpenseExcelDTOS) {
                OtherExpenseExcelDTO.ClassInfo classInfo = otherExpenseExcelDTO.getClassInfo();
                List<OtherExpenseExcelDTO.InfoItem> info = otherExpenseExcelDTO.getInfo();
                //设置模板数据
                Map<String, Object> datas = new HashMap<>();
                datas.put("supplier", classInfo.getSupplier());
                datas.put("time", classInfo.getTime());
                datas.put("pid", classInfo.getPid());
                datas.put("number", classInfo.getNumber());
                datas.put("total", classInfo.getTotal());
                datas.put("actual", classInfo.getActual());
                datas.put("money", classInfo.getMoney());
                datas.put("account", classInfo.getAccount());
                datas.put("people", classInfo.getPeople());
                datas.put("data", classInfo.getData());
                datas.put("nucleusUrl", classInfo.getNucleusUrl());
                datas.put("items", info);
                // 生成PDF
                // 获取桌面路径（跨平台）
                desktopPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "pdfTemp";

                // 创建桌面上的 pdfTemp 目录（如果不存在）
                File dir = new File(desktopPath);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                // 拼接 PDF 文件输出路径
                String outputPath = desktopPath + File.separator + classInfo.getNumber() + ".pdf";
                files.add(outputPath);
                pdfComponent.generateToFile("ocedetail.fo", datas, outputPath);
            }
        }
        String zipName = "pdfs.zip";
        if (desktopPath == null) {
            throw new RuntimeException("压缩文件zip失败");
        }
        String zipPath = desktopPath + File.separator + zipName;
        filesToZip(files, zipPath);
        //将本地文件读取成字节
        byte[] bytes = Files.readAllBytes(Paths.get(zipPath));
        // 删除文件
        for (String file : files) {
            deleteFile(file);
        }
        deleteFile(zipPath);
        // 响应给前端
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".pdf";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_PDF);
        return new ResponseEntity<>(bytes, headers, HttpStatus.CREATED);
    }

    private void filesToZip(List<String> files,String zipPath) throws IOException {
        FileOutputStream fos = new FileOutputStream(zipPath);
        ZipOutputStream zos = new ZipOutputStream(fos);
        for (String file : files) {
            File f = new File(file);
            FileInputStream fis = new FileInputStream(f);
            ZipEntry entry = new ZipEntry(f.getName());
            zos.putNextEntry(entry);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, len);
            }
            fis.close();
            zos.closeEntry();
        }
        zos.close();
    }

    /**
     * 删除指定路径文件
     */
    private void deleteFile(String filePath) {
        try {
            File file = new File(filePath);
            if (file.exists()) {
                boolean deleted = file.delete();
                if (!deleted) {
                    System.err.println("文件删除失败：" + filePath);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     *
     * @param file 上传的文件
     * @return JsonVO<String>
     */
    @Override
    @Transactional
    public JsonVO<OtherExpenseImportResultDTO> importOtherExpenseExcel(MultipartFile file) {
        int totalCount = 0;
        int successCount = 0;
        int failCount = 0;
        List<String> failMessages = new ArrayList<>();

        try {
            // 1. 校验文件
            if (file.isEmpty()) {
                return JsonVO.fail(new OtherExpenseImportResultDTO(0, 0, 0,
                        Collections.singletonList("文件为空")));
            }

            String filename = file.getOriginalFilename();
            if (filename == null || (!filename.endsWith(".xlsx") && !filename.endsWith(".xls"))) {
                return JsonVO.fail(new OtherExpenseImportResultDTO(0, 0, 0,
                        Collections.singletonList("请上传Excel文件")));
            }

            // 2. 定义存储容器
            List<Oce> oceList = new ArrayList<>();
            List<OceInfo> oceInfoList = new ArrayList<>();
            List<OceBill> oceBillList = new ArrayList<>();

            // 3. 使用 EasyExcel 读取多 Sheet
            try (InputStream inputStream = file.getInputStream()) {
                ExcelReader excelReader = EasyExcel.read(inputStream).build();

                ReadSheet sheet1 = EasyExcel.readSheet("其它支出单主表")
                        .head(Oce.class)
                        .registerReadListener(new PageReadListener<Oce>(oceList::addAll))
                        .build();

                ReadSheet sheet2 = EasyExcel.readSheet("其它支出单详情")
                        .head(OceInfo.class)
                        .registerReadListener(new PageReadListener<OceInfo>(oceInfoList::addAll))
                        .build();

                ReadSheet sheet3 = EasyExcel.readSheet("其它支出单核销详情")
                        .head(OceBill.class)
                        .registerReadListener(new PageReadListener<OceBill>(oceBillList::addAll))
                        .build();

                excelReader.read(sheet1, sheet2, sheet3);
                excelReader.finish();
            }

            // 4. 数据统计
            totalCount = oceList.size() + oceInfoList.size() + oceBillList.size();

            // 5. 过滤空行
            oceList.removeIf(o -> o.getId() == null || o.getId().trim().isEmpty());
            oceInfoList.removeIf(i -> i.getId() == null || i.getId().trim().isEmpty());
            oceBillList.removeIf(b -> b.getId() == null || b.getId().trim().isEmpty());

            // 6. 批量入库（防止空列表插入异常）
            if (!oceList.isEmpty()) oceMapper.insertBatchOce(oceList);
            if (!oceInfoList.isEmpty()) oceInfoMapper.insertBatchOceBill(oceInfoList);
            if (!oceBillList.isEmpty()) oceBillMapper.insertBatchtOceBill(oceBillList);

            successCount = totalCount;


            // 7. 返回成功结果
            OtherExpenseImportResultDTO result = new OtherExpenseImportResultDTO(
                    totalCount, successCount, failCount, failMessages
            );
            return JsonVO.success(result);

        } catch (Exception e) {
            //log.error("Excel 导入失败：{}", e.getMessage(), e);
            failCount = totalCount;
            failMessages.add("导入失败：" + e.getMessage());

            OtherExpenseImportResultDTO result = new OtherExpenseImportResultDTO(
                    totalCount, successCount, failCount, failMessages
            );
            return JsonVO.fail(result);
        }
    }
}
