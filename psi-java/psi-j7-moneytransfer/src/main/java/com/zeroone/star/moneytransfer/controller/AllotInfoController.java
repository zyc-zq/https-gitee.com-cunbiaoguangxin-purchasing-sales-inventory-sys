package com.zeroone.star.moneytransfer.controller;


import com.zeroone.star.moneytransfer.mapper.AllotInfoMapper;
import com.zeroone.star.moneytransfer.service.IAllotInfoService;
import com.zeroone.star.moneytransfer.service.IAllotService;
import com.zeroone.star.project.dto.j7.money.transfer.AllotInfoDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 转账单详情 前端控制器
 * </p>
 *
 * @author hh
 * @since 2025-10-24
 */
@RestController
@RequestMapping("/allot-info")
public class AllotInfoController {
    //书写新增allot_info的方法
    @Resource
    IAllotInfoService allotInfoService;

    @GetMapping("/listAllotInfo")
    public List<String> getAccountsName(){
        return allotInfoService.getAccountStringList();
    }

    @PostMapping("/addAllotInfo")
    public JsonVO<String> addAllotInfo(@RequestBody AllotInfoDTO allotInfoDTO){
        //这个pid也通过请求体来传
        allotInfoService.saveAllotInfo(allotInfoDTO);
    return JsonVO.success(allotInfoDTO.getId());
    }
}
