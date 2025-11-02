package com.zeroone.star.purchase.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zeroone.star.project.dto.j3.purchase.PurchaseReturnItemsDTO;
import com.zeroone.star.project.dto.j3.purchase.PurchaseUpdateDTO;
import com.zeroone.star.project.vo.JsonVO;
import com.zeroone.star.purchase.DO.BreInfoDO;
import com.zeroone.star.purchase.mapper.BreInfoMapper;
import com.zeroone.star.purchase.service.IBreInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 采购退货单详情 服务实现类
 * </p>
 *
 * @author 小夏
 * @since 2025-10-27
 */
@Service
@RequiredArgsConstructor
public class BreInfoServiceImpl extends ServiceImpl<BreInfoMapper, BreInfoDO> implements IBreInfoService {
    private final BreServiceImpl breServiceImpl;

    /**
     * 更新采购退货单 实现
     *
     * @param purchaseUpdateDTO 要更新的参数列表
     * @return 状态码 1成功 0失败
     * @author 景旭
     */
    @Transactional
    public JsonVO<Integer> updateBreInfoDo(PurchaseUpdateDTO purchaseUpdateDTO) {
        String pid = purchaseUpdateDTO.getPid();
        List<PurchaseReturnItemsDTO> returnItems = purchaseUpdateDTO.getReturnItems();
        ArrayList<BreInfoDO> updateList = new ArrayList<>();
        returnItems.forEach(item -> {
            try {
                BreInfoDO copy = copy(item);
                updateList.add(copy);
            } catch (Exception e) {
                throw new RuntimeException("参数封装出现异常" + e.getMessage());
            }
        });
        updateDO(purchaseUpdateDTO,pid,updateList);
        return JsonVO.success(1);
    }

    private void updateDO(PurchaseUpdateDTO purchaseUpdateDTO, String pid,List<BreInfoDO> updateList) {
        remove(new LambdaQueryWrapper<BreInfoDO>().eq(BreInfoDO::getPid, pid));
        updateList.forEach(this::save);
        breServiceImpl.updateBreDo(purchaseUpdateDTO);
    }

    private BreInfoDO copy(PurchaseReturnItemsDTO purchaseReturnItemsDTO) {
        BreInfoDO breInfoDO = new BreInfoDO();
        breInfoDO.setPid(purchaseReturnItemsDTO.getPid());
        breInfoDO.setGoods(purchaseReturnItemsDTO.getGoods());
        breInfoDO.setAttr(purchaseReturnItemsDTO.getAttr());
        breInfoDO.setUnit(purchaseReturnItemsDTO.getUnit());
        breInfoDO.setWarehouse(purchaseReturnItemsDTO.getWarehouse());
        breInfoDO.setBatch(purchaseReturnItemsDTO.getBatch());
        breInfoDO.setMfd(dateFormate(purchaseReturnItemsDTO.getMfd()));
        breInfoDO.setPrice(purchaseReturnItemsDTO.getPrice());
        breInfoDO.setNums(purchaseReturnItemsDTO.getNums());
        breInfoDO.setTotal(purchaseReturnItemsDTO.getTotal());
        breInfoDO.setData(purchaseReturnItemsDTO.getData());
        return breInfoDO;
    }

    @Transactional
    public JsonVO<Integer> deletePurchaseReturnForm(List<String> pids) {
        return remove(pids) ? JsonVO.success(1) : JsonVO.fail(0);
    }

    private boolean remove(List<String> pids) {
        if (check(pids)) {
            return false;
        }
        breServiceImpl.removeByIds(pids);
        this.remove(new LambdaQueryWrapper<BreInfoDO>()
                .in(BreInfoDO::getPid, pids));
        return true;
    }

    private boolean check(List<String> pids) {
        for (String pid : pids) {
            if (breServiceImpl.getById(pid).getExamine() == 1) {
                return true;
            }
        }
        return false;
    }

    private LocalDate dateFormate(String localDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.parse(localDate, formatter);
    }

}
