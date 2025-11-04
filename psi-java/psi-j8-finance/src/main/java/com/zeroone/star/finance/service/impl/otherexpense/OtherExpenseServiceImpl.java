package com.zeroone.star.finance.service.impl.otherexpense;

import cn.hutool.core.date.DateTime;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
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
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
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
@Validated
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
    public JsonVO<PageDTO<OtherExpenseDTO>> getExpenseList(OtherExpenseQuery query) {
        log.info("条件查询:{}", query);

        long pageIndex = query.getPageIndex() < 1 ? 1 : query.getPageIndex();
        long pageSize = query.getPageSize() < 1 ? 10 : query.getPageSize();

        // 需要总数：new Page<>(pi, ps)；不要总数就用 new Page<>(pi, ps, false)
        Page<OceSimpleViewDO> page = new Page<>(pageIndex, pageSize);

        // 分页查询（由插件自动拼 LIMIT 与 COUNT）
        IPage<OceSimpleViewDO> p = simpleViewMapper.selectByCondition(page, query);

        // DO -> DTO
        List<OtherExpenseDTO> rows = p.getRecords().stream().map(o -> {
            OtherExpenseDTO dto = new OtherExpenseDTO();
            BeanUtils.copyProperties(o, dto);
            return dto;
        }).collect(Collectors.toList());

        // 组装返回
        PageDTO<OtherExpenseDTO> pageDTO = new PageDTO<>();
        pageDTO.setPageIndex(p.getCurrent());
        pageDTO.setPageSize(p.getSize());
        pageDTO.setTotal(p.getTotal());
        pageDTO.setPages(p.getPages());
        pageDTO.setRows(rows);

        return JsonVO.success(pageDTO);
    }

    /**
     * 2.根据ID获取支出单详情
     *
     * @param id 查询ID
     * @return 支出单详情
     */
    @Transactional(readOnly = true)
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
     * 8.导出简表（基础字段）
     *
     * @param date
     * @return 表格
     */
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

    /**
     * 9. 导出详表（含明细字段）
     *
     * @param date
     * @return 表格
     */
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

    // 新增支出单
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addOtherExpense(OtherExpenseViewDTO otherExpense, List<OtherExpenseInfoViewDTO> otherExpenseInfoList) {
        // ===== 基础校验 =====
        if (otherExpense == null) {
            throw new RuntimeException("主表对象不能为空");
        }
        if (otherExpenseInfoList == null || otherExpenseInfoList.isEmpty()) {
            throw new RuntimeException("子表明细不能为空");
        }
        if (simpleViewMapper == null) {
            throw new RuntimeException("simpleViewMapper 未注入");
        }
        if (infoMapper == null) {
            throw new RuntimeException("infoMapper 未注入");
        }

        // ===== 自动生成主表ID =====
        String mainId = "oce" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        otherExpense.setId(mainId);

        // ===== 检查主表主键是否重复 =====
        OtherExpenseViewDTO existMain = simpleViewMapper.selectById(mainId);
        if (existMain != null) {
            throw new RuntimeException("主表主键重复: " + mainId);
        }

        // 检查account、frame、supplier、user、people字段是否存在于对应的表中
        if (simpleViewMapper.countAccountById(otherExpense.getAccount()) == 0) {
            throw new RuntimeException("账户不存在：" + otherExpense.getAccount());
        }
        if (simpleViewMapper.countFrameById(otherExpense.getFrame()) == 0) {
            throw new RuntimeException("组织不存在：" + otherExpense.getFrame());
        }
        if (simpleViewMapper.countSupplierById(otherExpense.getSupplier()) == 0) {
            throw new RuntimeException("供应商不存在：" + otherExpense.getSupplier());
        }
        if (simpleViewMapper.countPeopleById(otherExpense.getPeople()) == 0) {
            throw new RuntimeException("人员不存在：" + otherExpense.getPeople());
        }
        if (simpleViewMapper.countUserById(otherExpense.getUser()) == 0) {
            throw new RuntimeException("用户不存在：" + otherExpense.getUser());
        }

        // ===== 校验每个子表的 iet 是否存在 =====
        for (OtherExpenseInfoViewDTO detail : otherExpenseInfoList) {
            if (infoMapper.countIetById(detail.getIet()) == 0) {
                throw new RuntimeException("收支类别不存在：" + detail.getIet());
            }
        }

        // ===== 校验总金额与主表一致性 =====
        BigDecimal total = otherExpenseInfoList.stream()
                .map(i -> i.getMoney() == null ? BigDecimal.ZERO : i.getMoney())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        otherExpense.setTotal(total);

        // ===== 主表和子表金额一致性校验 =====
        if (otherExpense.getTotal().compareTo(total) != 0 ||
                otherExpense.getActual().compareTo(total) != 0 ||
                otherExpense.getMoney().compareTo(total) != 0) {
            throw new RuntimeException("主表金额不一致：子表金额总和为 " + total +
                    "，但 单据金额 =" + otherExpense.getTotal() +
                    "，实际金额 =" + otherExpense.getActual() +
                    "，实付金额 =" + otherExpense.getMoney());
        }

        // ===== 主表的金额校验 =====
        if (otherExpense.getActual().compareTo(total) > 0) {
            throw new RuntimeException("实际金额不能大于单据金额");
        }
        if (otherExpense.getMoney().compareTo(otherExpense.getActual()) > 0) {
            throw new RuntimeException("实付金额不能大于实际金额");
        }

        // ===== 默认审核与核销状态 =====
        otherExpense.setExamine(0);
        otherExpense.setNucleus(0);

        // ===== 插入主表 =====
        int r1 = simpleViewMapper.insertOce(otherExpense);

        // ===== 生成并插入子表 =====
        for (OtherExpenseInfoViewDTO detail : otherExpenseInfoList) {
            // 子表主键 = 时间戳 + 随机后缀，防止重复
            String detailId = "oce_info" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"))
                    + "_" + UUID.randomUUID().toString().substring(0, 6);
            detail.setId(detailId);
            detail.setPid(mainId);
        }
        int r2 = infoMapper.insertOceInfoView(otherExpenseInfoList);

        return r1 > 0 && r2 > 0;
    }

    // 修改支出单
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateOtherExpense(OtherExpenseViewDTO otherExpense, List<OtherExpenseInfoViewDTO> otherExpenseInfoList) {
        // ===== 校验主表存在性 =====
        OtherExpenseViewDTO origin = simpleViewMapper.selectById(otherExpense.getId());
        if (origin == null) {
            throw new RuntimeException("单据不存在");
        }
        if (origin.getExamine() != 0) {
            throw new RuntimeException("单据[" + otherExpense.getId() + "]已审核，不能修改");
        }

        // ===== 校验子表 =====
        if (otherExpenseInfoList == null || otherExpenseInfoList.isEmpty()) {
            throw new RuntimeException("子表明细不能为空");
        }

        // 检查account、frame、supplier、user、people字段是否存在于对应的表中
        if (simpleViewMapper.countAccountById(otherExpense.getAccount()) == 0) {
            throw new RuntimeException("账户不存在：" + otherExpense.getAccount());
        }
        if (simpleViewMapper.countFrameById(otherExpense.getFrame()) == 0) {
            throw new RuntimeException("组织不存在：" + otherExpense.getFrame());
        }
        if (simpleViewMapper.countSupplierById(otherExpense.getSupplier()) == 0) {
            throw new RuntimeException("供应商不存在：" + otherExpense.getSupplier());
        }
        if (simpleViewMapper.countPeopleById(otherExpense.getPeople()) == 0) {
            throw new RuntimeException("人员不存在：" + otherExpense.getPeople());
        }
        if (simpleViewMapper.countUserById(otherExpense.getUser()) == 0) {
            throw new RuntimeException("用户不存在：" + otherExpense.getUser());
        }

        // ===== 校验每个子表的 iet 是否存在 =====
        for (OtherExpenseInfoViewDTO detail : otherExpenseInfoList) {
            if (infoMapper.countIetById(detail.getIet()) == 0) {
                throw new RuntimeException("收支类别不存在：" + detail.getIet());
            }
        }

        // ===== 重新计算总金额 =====
        BigDecimal total = otherExpenseInfoList.stream()
                .map(i -> i.getMoney() == null ? BigDecimal.ZERO : i.getMoney())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        otherExpense.setTotal(total);

        // ===== 主表和子表金额一致性校验 =====
        if (otherExpense.getTotal().compareTo(total) != 0 ||
                otherExpense.getActual().compareTo(total) != 0 ||
                otherExpense.getMoney().compareTo(total) != 0) {
            throw new RuntimeException("主表金额不一致：子表金额总和为 " + total +
                    "，但 单据金额 =" + otherExpense.getTotal() +
                    "，实际金额 =" + otherExpense.getActual() +
                    "，实付金额 =" + otherExpense.getMoney());
        }

        // ===== 主表的金额校验 =====
        if (otherExpense.getActual().compareTo(total) > 0) {
            throw new RuntimeException("实际金额不能大于单据金额");
        }
        if (otherExpense.getMoney().compareTo(otherExpense.getActual()) > 0) {
            throw new RuntimeException("实付金额不能大于实际金额");
        }

        // ===== 更新主表 =====
        int r1 = simpleViewMapper.updateOce(otherExpense);

        // ===== 删除旧子表 =====
        infoMapper.deleteOceInfoView(otherExpense.getId());

        // ===== 新增新子表 =====
        for (OtherExpenseInfoViewDTO detail : otherExpenseInfoList) {
            String detailId = "oce_info" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"))
                    + "_" + UUID.randomUUID().toString().substring(0, 6);
            detail.setId(detailId);
            detail.setPid(otherExpense.getId());
        }
        int r2 = infoMapper.insertOceInfoView(otherExpenseInfoList);

        return r1 > 0 && r2 > 0;
    }

    // 批量审核/反审核
    @Override
    public boolean examineOtherExpense(List<String> ids, boolean approve) {
        if (ids == null || ids.isEmpty())
            throw new RuntimeException("未选择导出数据内容");

        int examine = approve ? 1 : 0; // 1=已审核, 0=未审核
        int count = simpleViewMapper.updateExamine(ids, examine);

        if (count > 0) {
            System.out.println("操作单据成功");
            return true;
        } else {
            System.out.println("操作单据失败");
            return false;
        }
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
