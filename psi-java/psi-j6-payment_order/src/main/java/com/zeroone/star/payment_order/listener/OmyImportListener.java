package com.zeroone.star.payment_order.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.zeroone.star.project.components.easyexcel.ExcelReadListener;
import com.zeroone.star.project.dto.j6.payment_order.OmyImportDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * 付款单导入监听器（用于收集Excel读取的数据）
 */
public class OmyImportListener extends ExcelReadListener<OmyImportDTO> {

    // 存储读取到的数据
    private List<OmyImportDTO> dataList = new ArrayList<>();

    @Override
    public void invoke(OmyImportDTO data, AnalysisContext context) {
        // 每读取一行数据，添加到列表
        dataList.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {

    }

    // 提供获取数据的方法
    public List<OmyImportDTO> getDataList() {
        return dataList;
    }
}
