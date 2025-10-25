package com.zeroone.star.basic_information.service.impl;

import com.zeroone.star.basic_information.entity.Supplier;
import com.zeroone.star.basic_information.mapper.SupplierMapper;
import com.zeroone.star.basic_information.service.ISupplierService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.components.fastdfs.FastDfsClientComponent;
import com.zeroone.star.project.components.fastdfs.FastDfsFileInfo;
import com.zeroone.star.project.dto.j6.basic_information.supplier_management.SupplierDTO;
import com.zeroone.star.project.query.j6.basic_information.supplier_management.supplierListQuery;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.project.vo.j6.basic_information.supplier_management.ImportResultVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * <p>
 * 供应商 服务实现类
 * </p>
 *
 * @author 趣味生煎
 * @since 2025-10-21
 */
@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements ISupplierService {

    @Resource
    MsSupplierMapper ms;

    @Resource
    FastDfsClientComponent dfs;

    @Value("${fastdfs.nginx-servers}")
    private String fileServerUrl;


    @Override
    public SupplierDTO getById(Integer id) {
        Supplier supplier = baseMapper.selectById(id);
        if (supplier == null) {
            return null;
        }
        return ms.supplierToSupplierDto(supplier);
    }

    @Override
    public ImportResultVO importSuppliers(MultipartFile file,String url) {


        return null;

    }

    @Override
    public String exportSuppliers(supplierListQuery query) {
        return null;
    }

    @Override
    public String downloadTemplate() {
        return null;
    }

}

//    // 获取文件后缀名
//    String filename = file.getOriginalFilename();
//    String extName = filename.substring(filename.lastIndexOf(".") + 1);
//
//
//    // 上传文件到FastDFS文件服务器
//    FastDfsFileInfo info = dfs.uploadFile(file.getBytes(), extName);
//        if (info != null){
//                String fileUrl = dfs.fetchUrl(info, fileServerUrl, true);
//
//                // 调用供应商服务处理导入
//                ImportResultVO importResult = supplierService.importSuppliers(file,fileUrl);
//                return JsonVO.success(importResult);
//                }
//                return JsonVO.fail(null);
