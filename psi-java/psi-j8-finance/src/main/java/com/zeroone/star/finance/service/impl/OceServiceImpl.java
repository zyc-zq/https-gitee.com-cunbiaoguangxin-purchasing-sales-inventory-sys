package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.Oce;
import com.zeroone.star.finance.mapper.OceBillMapper;
import com.zeroone.star.finance.mapper.OceInfoMapper;
import com.zeroone.star.finance.mapper.OceMapper;
import com.zeroone.star.finance.service.IOceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 其它支出单 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
@Transactional
public class OceServiceImpl extends ServiceImpl<OceMapper, Oce> implements IOceService {

    @Resource
    private OceMapper oceMapper;

    @Resource
    private OceBillMapper oceBillMapper;

    @Resource
    private OceInfoMapper oceInfoMapper;

    /**
     * 删除其他的支出单
     * @param ids 支出单id集合
     * @return JsonVO<String>
     */
    @Override
    public JsonVO<String> deleteOtherExpenseForm(List<String> ids) {
        try {
            // 1. 先删除子表数据
            // 删除oce_bill子表
            oceBillMapper.deleteByPids(ids);
            // 删除oce_info子表
            oceInfoMapper.deleteByPids(ids);

            // 2. 再删除主表数据
            // 删除oce主表
            oceMapper.deleteByIds(ids);
            return JsonVO.success("批量删除其他支出单成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonVO.fail("批量删除失败：" + e.getMessage());
        }
    }
}
