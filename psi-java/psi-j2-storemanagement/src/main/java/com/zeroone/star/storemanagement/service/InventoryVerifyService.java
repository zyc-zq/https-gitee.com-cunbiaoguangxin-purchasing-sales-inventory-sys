package com.zeroone.star.storemanagement.service;

import com.zeroone.star.project.dto.PageDTO;
import com.zeroone.star.project.dto.j2.store.InventoryVerifyListDTO;
import com.zeroone.star.project.dto.j2.store.OtherInListInfoDTO;
import com.zeroone.star.project.dto.j2.store.OtherOutListInfoDTO;

public interface InventoryVerifyService {
    /**
     * 获取盘盈单数据
     * @param inventoryVerifyList
     * @return
     */
    PageDTO<OtherInListInfoDTO> getInventoryPlus(InventoryVerifyListDTO inventoryVerifyList);

    /**
     * 获取盘亏单数据
     * @param inventoryVerifyList
     * @return
     */
    PageDTO<OtherOutListInfoDTO> getInventoryReduce(InventoryVerifyListDTO inventoryVerifyList);

    /**
     * 导出库存盘点单
     * @param inventoryVerifyList
     * @return
     */
    byte[] exportInventoryVerifyExcel(InventoryVerifyListDTO inventoryVerifyList);
}
