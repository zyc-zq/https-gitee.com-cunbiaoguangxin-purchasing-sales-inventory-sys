package com.zeroone.star.storemanagement.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

@Component
public class CustomMetaObjectHandler implements MetaObjectHandler {
    // 雪花算法生成器（可自定义workerId、datacenterId）
    private final IdentifierGenerator idGenerator = new DefaultIdentifierGenerator();
    @Override
    public void insertFill(MetaObject metaObject) {
        // 处理id字段
        if (getFieldValByName("id", metaObject) == null) {
            setFieldValByName("id", idGenerator.nextId(null), metaObject);
        }
        // 处理pid字段
        if (getFieldValByName("pid", metaObject) == null) {
            setFieldValByName("pid", idGenerator.nextId(null), metaObject);
        }
        // 处理goods字段
        if (getFieldValByName("goods", metaObject) == null) {
            setFieldValByName("goods", idGenerator.nextId(null), metaObject);
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {

    }
}
