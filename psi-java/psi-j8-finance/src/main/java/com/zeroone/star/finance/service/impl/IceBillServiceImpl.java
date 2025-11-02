package com.zeroone.star.finance.service.impl;

import com.zeroone.star.finance.entity.IceBill;
import com.zeroone.star.finance.mapper.IceBillMapper;
import com.zeroone.star.finance.service.IIceBillService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zeroone.star.project.dto.j8.finance.otherexpense.OtherExpenseImportResultDTO;
import com.zeroone.star.project.vo.JsonVO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 其它收入单核销详情 服务实现类
 * </p>
 *
 * @author 幻風
 * @since 2025-10-24
 */
@Service
public class IceBillServiceImpl extends ServiceImpl<IceBillMapper, IceBill> implements IIceBillService {


}
