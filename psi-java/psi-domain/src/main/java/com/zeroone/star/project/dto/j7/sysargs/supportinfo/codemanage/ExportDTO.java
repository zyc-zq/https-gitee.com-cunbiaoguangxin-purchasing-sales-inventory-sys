package com.zeroone.star.project.dto.j7.sysargs.supportinfo.codemanage;

import lombok.Data;

import java.util.List;

@Data

public class ExportDTO {

    private String path;

    private List<ExportCodeDTO> codeList;
}
