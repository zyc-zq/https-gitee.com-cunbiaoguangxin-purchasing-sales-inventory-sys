package com.zeroone.star.moneytransfer.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IAllotExportImportService {
    public byte[] exportAllotDetail(List<String> ids);
    public boolean importAllot(MultipartFile file);
    public byte[] exportAllot(List<String> ids);
}