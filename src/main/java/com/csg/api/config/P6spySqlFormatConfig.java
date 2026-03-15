package com.csg.api.config;

import com.p6spy.engine.spy.appender.MessageFormattingStrategy;
import org.apache.commons.lang3.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;


public class P6spySqlFormatConfig implements MessageFormattingStrategy {

	/**
	 * 日志格式化方式（打印SQL日志会进入此方法，耗时操作，生产环境不建议使用）
	 *
	 * @param connectionId: 连接ID
	 * @param now:          当前时间
	 * @param elapsed:      花费时间
	 * @param category:     类别
	 * @param prepared:     预编译SQL
	 * @param sql:          最终执行的SQL
	 * @param url:          数据库连接地址
	 * @return 格式化日志结果
	 **/
	@Override
	public String formatMessage(int connectionId, String now, long elapsed, String category, String prepared, String sql, String url) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return StringUtils.isNotBlank(sql) ? df.format(new Date()) + " | 耗时 " + elapsed + " ms | SQL ：" + StringUtils.LF + sql.replaceAll("[\\s]+", StringUtils.SPACE) + ";" : "";
	}
}
