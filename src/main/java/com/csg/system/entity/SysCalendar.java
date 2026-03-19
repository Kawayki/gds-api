package com.csg.system.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
* <p>
*   
* </p>
*
* @author zzz
* @since 2026-03-17
*/
@Data
@TableName("T_SYS_CALENDAR")
public class SysCalendar implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
    * 年份
    */
    @TableField("CALE_YEAR")
    private String caleYear;

    /**
    * 月份
    */
    @TableField("CALE_MONTH")
    private Integer caleMonth;

    /**
    * 日期
    */
    @TableField("CALE_DATE")
    private Date caleDate;


    @TableField("CALE_WEEK")
    private String caleWeek;

    /**
    * 工作日
    */
    @TableField("IS_WORKDAY")
    private Integer isWorkday;

    @TableField("DATE_START")
    private Date dateStart;

    /**
    * 工作日
    */
    @TableField("CALE_WORKDAY")
    private Integer caleWorkday;


    @TableField("DATE_END")
    private Date dateEnd;



}
