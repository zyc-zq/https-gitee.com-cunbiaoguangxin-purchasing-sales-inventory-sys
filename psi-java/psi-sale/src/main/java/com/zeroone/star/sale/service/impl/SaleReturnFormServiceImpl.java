package com.zeroone.star.sale.service.impl;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zeroone.star.project.components.easyexcel.EasyExcelComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsClientComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.components.user.UserDTO;
import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnDTO;
import com.zeroone.star.project.dto.j4.sale.SaleReturnInfoDTO;
import com.zeroone.star.project.query.j4.sale.SaleReturnQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.sale.entity.SaleReturnInfo;
import com.zeroone.star.sale.mapper.SaleReturnMapper;
import com.zeroone.star.sale.service.SaleReturnFormService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;

@Service
@Slf4j
public class SaleReturnFormServiceImpl implements SaleReturnFormService {

    @Resource
    SaleReturnMapper saleReturnMapper;

    @Resource
    private EasyExcelComponent easyExcel;

    @Resource
    private FastDfsClientComponent dfs;

    @Resource
    private ThreadPoolExecutor importReturnThreadPoolExecutor;

    @Value("${fastdfs.nginx-servers}")
    private String fileServerUrl;
    @Override
    public PageDTO<SaleReturnDTO> pageSaleReturn(SaleReturnQuery saleReturnQuery) {

        Long pageSize = saleReturnQuery.getPageSize() < 1 ? 10 : saleReturnQuery.getPageSize();
        Long pageIndex = saleReturnQuery.getPageIndex() < 1 ? 1 : saleReturnQuery.getPageIndex();

        Page<SaleReturnDTO> page = new Page<>(pageIndex, pageSize);
        Page<SaleReturnDTO> resultPage = saleReturnMapper.selectSaleReturnPage(page, saleReturnQuery);

        PageDTO<SaleReturnDTO> pageDTO = PageDTO.create(resultPage);

        return pageDTO;
    }

    @Override
    public List<SaleReturnInfoDTO> listSaleReturnInfo(String id) {
        List<SaleReturnInfoDTO> list = saleReturnMapper.selectSaleRReturnInfo(id);
        return Collections.emptyList();
    }

    @SneakyThrows
    @Override
    public String importFund(MultipartFile file) {
        //获取文件后缀名
        String originalFilename = file.getOriginalFilename();
        String extName = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        if (originalFilename == null || !originalFilename.endsWith(".xlsx")) {
            throw new RuntimeException("请上传以.xlsx结尾的Excel文件");
        }
        //上传
        FastDfsFileInfo info = dfs.uploadFile(file.getBytes(), extName);
        String path = dfs.fetchUrl(info, fileServerUrl, true);
        List<SaleReturnInfo> saleReturnInfos = easyExcel.parseExcel(path, SaleReturnInfo.class);
        if (CollectionUtils.isEmpty(saleReturnInfos)) {
            log.info("Excel文件内容为空");
            return path;
        }

        int size = saleReturnInfos.size();
        int count = 0;
        int batchSize = 1000;

        // 使用CountDownLatch等待所有任务完成                   设置数量
        CountDownLatch countDownLatch = new CountDownLatch((size + batchSize - 1) / batchSize);

        while (count < size) {
            int end = Math.min(count + batchSize, size);
            List<SaleReturnInfo> tempList = saleReturnInfos.subList(count, end);
            importReturnThreadPoolExecutor.execute(() -> {
                try {
                    saleReturnMapper.insertBath(tempList);
                    log.info("批量插入成功，数量：{}", tempList.size());
                } catch (Exception e) {
                    log.error("批量插入失败", e);
                } finally {
                    countDownLatch.countDown();
                }
            });
            count = end;
        }

        // 等待所有任务完成
        countDownLatch.await();
        log.info("所有数据导入完成，总数量：{}", size);
        return path;
    }

    @SneakyThrows
    @Override
    public String exportDetailFund() {
        List<SaleReturnInfo> allData = new ArrayList<>();
        int pageNum = 1;
        int batch_size = 1000;
        ByteArrayOutputStream out = null;
        try {
            while(true){
                int start = (pageNum - 1) * batch_size;
                List<SaleReturnInfo> batchList = saleReturnMapper.selectSaleReturnByPage(start, batch_size);
                if (CollectionUtils.isEmpty(batchList)) {
                    break;
                }
                allData.addAll(batchList);
                pageNum ++;
            }
            if (CollectionUtils.isEmpty(allData)) {
                log.warn("无销售退货数据可导出");
                return "无数据可导出";
            }

            out = new ByteArrayOutputStream();
            // 生成Excel到流
            easyExcel.export("用户信息", out, SaleReturnInfo.class, allData);
            out.flush();

            // 上传到DFS：此时流已刷新，字节数组有完整数据
            String fileName = "returnFund-" + DateTime.now().toString("yyyyMMddHHmmssS") + ".xlsx";
            FastDfsFileInfo xlsx = dfs.uploadFile(out.toByteArray(), "xlsx");

            // 生成下载URL并返回
            if (xlsx != null) {
                String downloadUrl = dfs.fetchUrl(xlsx, fileServerUrl, true);
                StringBuilder urlBuilder = new StringBuilder(downloadUrl);
                urlBuilder.append("?filename=").append(URLEncoder.encode(fileName, "UTF-8"));
                return urlBuilder.toString();
            }
        } catch (Exception e) {
            // 捕获异常，避免流未关闭导致资源泄露（可选：加日志记录异常）
            e.printStackTrace();
            return "Excel生成或上传失败：" + e.getMessage();
        } finally {
            // 关闭流（
            if (out != null) {
                out.close();
            }
        }

        // 6. 上传失败的兜底返回
        return "Excel上传文件服务失败";
    }
}
