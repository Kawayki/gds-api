package com.csg.system.audit;

import com.csg.system.entity.enums.OperType;

import java.lang.annotation.*;

/**
 * 用于记录操作审计日志的自定义注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuditLog {

    /**
     * 操作模块名称（如 "订单模块", "用户模块"）
     */
    String name();

    /**
     * 操作类型（如 "创建", "修改", "删除"）
     */
    OperType operType();

}
