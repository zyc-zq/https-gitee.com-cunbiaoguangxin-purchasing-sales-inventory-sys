package com.zeroone.star.project.j7.money.transfer;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AddAllotDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotDetailDTO;
import com.zeroone.star.project.dto.j7.money.transfer.AllotListDTO;
import com.zeroone.star.project.query.j7.money.transfer.AllotQuery;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


/**
 * 类名：AllotApis
 * 包名：com.zeroone.star.project.j7.money.transfer
 * 描述：转账单接口
 * 作者：hh
 * 创建日期：2025/10/18
 * 版本号：V1.0
 */

public interface AllotApis {
	
    JsonVO<PageDTO<AllotListDTO>> allotList(AllotQuery query);

    JsonVO<String>add(AddAllotDTO allotDTO);

    JsonVO<AllotDetailDTO> detail(String id);

    public JsonVO<Object> importAllot(MultipartFile file);

    public ResponseEntity<byte[]> exportAllot(List<Integer> ids);

    public ResponseEntity<byte[]> exportAllotDetail(List<Integer> ids);

}

