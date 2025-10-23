package com.zeroone.star.finance.service.impl.otherexpense;

import cn.hutool.core.date.DateTime;
import com.alibaba.fastjson.JSON;
import com.zeroone.star.finance.service.otherexpense.OtherExpenseService;
import com.zeroone.star.project.components.easyexcel.*;
import com.zeroone.star.project.components.pdf.PdfComponent;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OceBillDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseDetailDTO;
import lombok.SneakyThrows;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.annotation.Resource;
import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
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
        List<OtherExpenseDetailDTO> otherExpenseDetailDTOs = JSON.parseArray(date, OtherExpenseDetailDTO.class);
        if (!otherExpenseDetailDTOs.isEmpty()) {
            for (OtherExpenseDetailDTO otherExpenseDetailDTO : otherExpenseDetailDTOs) {
                OtherExpenseDetailDTO.ClassInfo classInfo = otherExpenseDetailDTO.getClassInfo();
                List<OtherExpenseDetailDTO.InfoItem> info = otherExpenseDetailDTO.getInfo();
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
}
