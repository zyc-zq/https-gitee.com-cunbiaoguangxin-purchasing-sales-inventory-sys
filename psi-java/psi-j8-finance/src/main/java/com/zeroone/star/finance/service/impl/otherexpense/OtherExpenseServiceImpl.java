package com.zeroone.star.finance.service.impl.otherexpense;

import cn.hutool.core.date.DateTime;
import com.zeroone.star.finance.entity.OceDetailViewDO;
import com.zeroone.star.finance.entity.OceInfoViewDO;
import com.zeroone.star.finance.entity.OceSimpleViewDO;
import com.zeroone.star.finance.mapper.otherexpense.OceDetailViewMapper;
import com.zeroone.star.finance.mapper.otherexpense.OceInfoViewMapper;
import com.zeroone.star.finance.mapper.otherexpense.OceSimpleViewMapper;
import com.zeroone.star.finance.service.otherexpense.OtherExpenseService;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.components.pdf.PdfComponent;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j8.finance.otherexpense.*;
import com.zeroone.star.project.query.j8.finance.othexpense.OtherExpenseQuery;
import com.zeroone.star.project.vo.JsonVO;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 其它支出单服务实现
 * ---------------------------------
 * 功能模块：
 * 1. 获取支出单列表（支持条件查询 + 分页）
 * 2. 获取指定支出单详情
 * 3. 新增支出单
 * 4. 修改支出单
 * 5. 审核/反审核支出单（支持批量）
 * 6. 删除支出单（支持批量）
 * 7. 导入数据（Excel/CSV）
 * 8. 导出简表（基础字段）
 * 9. 导出详表（含明细字段）
 */
@Slf4j
@Service
public class OtherExpenseServiceImpl implements OtherExpenseService {
    @Resource
    private EasyExcelComponent easyExcel;

    @Resource
    private PdfComponent pdfComponent;

    @Resource
    private OceDetailViewMapper detailMapper;

    @Resource
    private OceSimpleViewMapper simpleViewMapper;

    @Resource
    private OceInfoViewMapper infoMapper;

    /**
     * 1.获取支出单列表（支持条件 + 分页）
     *
     * @param query 查询参数
     * @return 其它支出单列表
     */
    @Override
    public JsonVO<PageDTO<OtherExpenseDTO>> getExpenseList(OtherExpenseQuery query) {
        log.info("条件查询:{}", query);
        //获取数据总数
        long total = simpleViewMapper.countByCondition(query);
        //转化DO为结果
        List<OceSimpleViewDO> doList = simpleViewMapper.selectByCondition(query);
        List<OtherExpenseDTO> dtoList = doList.stream().map(o -> {
            OtherExpenseDTO dto = new OtherExpenseDTO();
            BeanUtils.copyProperties(o, dto);
            return dto;
        }).collect(Collectors.toList());
        //构建结果
        PageDTO<OtherExpenseDTO> pageDTO = new PageDTO<>();
        pageDTO.setPageIndex(query.getPageIndex());
        pageDTO.setPageSize(query.getPageSize());
        pageDTO.setTotal(total);
        pageDTO.setRows(dtoList);
        pageDTO.setPages((total + query.getPageSize() - 1) / query.getPageSize());
        return JsonVO.success(pageDTO);
    }

    /**
     * 2.根据ID获取支出单详情
     *
     * @param id 查询ID
     * @return 支出单详情
     */
    @Transactional(readOnly = true)
    @Override
    public JsonVO<OtherExpenseDetailDTO> getDetailById(String id) {
        log.info("获取id为{}支出单详情", id);
        //获取主DO列表,copy值
        OceDetailViewDO mainDO = detailMapper.selectById(id);
        //为空说明不存在
        if (mainDO == null) return JsonVO.create(null, 404, "单据ID不存在");
        OtherExpenseDetailDTO mainDTO = new OtherExpenseDetailDTO();
        BeanUtils.copyProperties(mainDO, mainDTO);
        //获取信息DO列表,转化为信息DTO列表
        List<OceInfoViewDO> infoDOS = infoMapper.selectByPid(id);
        mainDTO.setInfo(infoDOS.stream().map(info -> {
            OtherExpenseInfoDTO dto = new OtherExpenseInfoDTO();
            BeanUtils.copyProperties(info, dto);
            return dto;
        }).collect(Collectors.toList()));
        return JsonVO.success(mainDTO);
    }

    /**
     * 导出选中ids的其它支出单excel
     * @param ids 支出单ID列表
     * @return ResponseEntity<byte[]> excel文件
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> export(List<String> ids) {
        List<OceSimpleViewDO> doList = simpleViewMapper.selectByIds(ids);
        List<OtherExpenseDTO> dtoList = doList.stream().map(o -> {
            OtherExpenseDTO dto = new OtherExpenseDTO();
            BeanUtils.copyProperties(o, dto);
            return dto;
        }).collect(Collectors.toList());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        easyExcel.export("其它支出单", out, OtherExpenseDTO.class, dtoList);
        HttpHeaders headers = new HttpHeaders();
        String filename = "rep-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        ResponseEntity<byte[]> res = new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.CREATED);
        out.close();
        return res;
    }

    /**
     * 批量导出其它支出单明细excel
     * @param ids 支出单ID列表
     * @return ResponseEntity<byte[]> excel
     */
    @SneakyThrows
    @Override
    public ResponseEntity<byte[]> exportDetail(List<String> ids) {
        String desktopPath = null;
        List<String> files = new ArrayList<>();
        List<OtherExpenseDetailDTO> detailDTOList = new ArrayList<>();
        for (String id : ids) {
            // 获取主单信息
            OceDetailViewDO mainDO = detailMapper.selectById(id);
            if(mainDO == null) continue;
            OtherExpenseDetailDTO mainDTO = new OtherExpenseDetailDTO();
            BeanUtils.copyProperties(mainDO, mainDTO);
            // 获取明细信息
            List<OceInfoViewDO> infoDOS = infoMapper.selectByPid(id);
            List<OtherExpenseInfoDTO> infoDTOS = new ArrayList<>();
            if(infoDOS != null) {
                for (OceInfoViewDO infoDO : infoDOS) {
                    OtherExpenseInfoDTO infoDTO = new OtherExpenseInfoDTO();
                    BeanUtils.copyProperties(infoDO, infoDTO);
                    infoDTOS.add(infoDTO);
                }
            }
            mainDTO.setInfo(infoDTOS);
            detailDTOList.add(mainDTO);
        }
        if(detailDTOList.isEmpty()) return null;
        for (OtherExpenseDetailDTO otherExpenseDetailDTO : detailDTOList) {
            Map<String, Object> datas = new HashMap<>();
            datas.put("supplier", otherExpenseDetailDTO.getSupplier());
            datas.put("time", otherExpenseDetailDTO.getTime());
            datas.put("pid", otherExpenseDetailDTO.getId());
            datas.put("number", otherExpenseDetailDTO.getNumber());
            datas.put("total", otherExpenseDetailDTO.getTotal());
            datas.put("actual", otherExpenseDetailDTO.getActual());
            datas.put("money", otherExpenseDetailDTO.getMoney());
            datas.put("account", otherExpenseDetailDTO.getAccount());
            datas.put("people", otherExpenseDetailDTO.getPeople());
            datas.put("data", otherExpenseDetailDTO.getData());
            datas.put("items", otherExpenseDetailDTO.getInfo());
            // 生成PDF
            // 获取桌面路径（跨平台）
            desktopPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "pdfTemp";

            // 创建桌面上的 pdfTemp 目录（如果不存在）
            File dir = new File(desktopPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // 拼接 PDF 文件输出路径
            String outputPath = desktopPath + File.separator + otherExpenseDetailDTO.getNumber() + ".pdf";
            files.add(outputPath);
            pdfComponent.generateToFile("ocedetail.fo", datas, outputPath);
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
        String filename = "rep-detail-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".zip";
        headers.setContentDispositionFormData("attachment", filename);
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        return new ResponseEntity<>(bytes, headers, HttpStatus.CREATED);
    }

    private void filesToZip(List<String> files, String zipPath) throws IOException {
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
