package com.csg.api;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import org.apache.logging.log4j.util.Strings;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CodeAutoGenerator {


	private static final String projectPath = getProjectPath();
	private static final String tablePrefix = "T";
	private static final String packAgePath = getPackAgePath();

	/**
	 * 数据源配置
	 */
	private static final DataSourceConfig.Builder DATA_SOURCE_CONFIG = new DataSourceConfig
			.Builder("jdbc:dm://42.194.251.28:5236", "CSG", "Csg@123456");
	static {
		DATA_SOURCE_CONFIG.schema("CSG_GRID");
	}


	// 处理 all 情况
	protected static List<String> getTables(String tables) {
		return "all".equals(tables) ? Collections.emptyList() : Arrays.asList(tables.split(","));
	}


	// 处理 all 情况
	protected static String getPackAge(String packAge) {
		return Strings.isNotBlank(packAge) && !"null".equals(packAge) ? getPackAgePath() + "." + packAge : getPackAgePath() + ".csg";
	}

	/**
	 * 执行 run
	 */
	public static void main(String[] args) throws SQLException {

		System.out.println("projectPath:" + projectPath);
		System.out.println("packAgePath:" + getPackAgePath());
		FastAutoGenerator.create(DATA_SOURCE_CONFIG)
				.globalConfig(builder -> builder
						.outputDir(projectPath + "/src/main/java")
						.author("zzz")
						.enableSwagger() // 开启 swagger 模式
						.dateType(DateType.ONLY_DATE)
						.commentDate("yyyy-MM-dd"))
				.packageConfig((scanner, builder) -> {
					builder.parent(getPackAge(scanner.apply("请输包名："))) // 设置父包名
							.controller("controller")
							.entity("entity")
							.service("service")
							.mapper("mapper")
							.pathInfo(Collections.singletonMap(OutputFile.xml, projectPath + "/src/main/resources/mapper")); // 设置mapperXml生成路径
				})
				.strategyConfig((scanner, builder) -> {
					builder.addInclude(getTables(scanner.apply("请输入表名，多个英文逗号分隔？所有输入 all"))) // 设置需要生成的表名
							.addTablePrefix(tablePrefix)
							.serviceBuilder()
							.superServiceImplClass(ServiceImpl.class)
							.formatServiceFileName("%sService")
							.formatServiceImplFileName("%sServiceImpl")
							.entityBuilder()
							.formatFileName("%s")
							.enableLombok()
							.enableTableFieldAnnotation()
							.controllerBuilder()
							.formatFileName("%sController")
							.enableRestStyle()
							.enableHyphenStyle()
							.mapperBuilder()
							.superClass(BaseMapper.class)
							.formatMapperFileName("%sMap")
							.enableMapperAnnotation()
							.formatXmlFileName("%sMapper"); // 设置过滤表前缀
				})
				.templateConfig(builder -> {
					// 实体类使用我们自定义模板
					builder.entity("ftl/entity.java");
					builder.service("ftl/service.java");
					builder.serviceImpl("");
					builder.mapper("ftl/mapper.java");
					builder.controller("ftl/controller.java");
				})
				.templateEngine(new FreemarkerTemplateEngine())
				.execute();
	}


	public static String getProjectPath() {
		File directory = new File("");// 参数为空
		try {
			return directory.getCanonicalPath();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getPackAgePath() {
		String packAge = CodeAutoGenerator.class.getPackage().getName();
		return packAge.substring(0, packAge.lastIndexOf("."));
	}
}
