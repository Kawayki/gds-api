package com.csg.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;

@Slf4j
@EnableScheduling
@EnableAsync
@SpringBootApplication(
		scanBasePackages = {"com.csg.api", "com.csg.system", "com.csg.auth", "com.csg.gdsWorkMasterPlan"},
		exclude = {org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class}
)
public class ApiApplication {
	public static void main(String[] args) throws UnknownHostException {
		ConfigurableApplicationContext application = SpringApplication.run(ApiApplication.class, args);
		Environment env = application.getEnvironment();
		String port = env.getProperty("server.port");
		String path = env.getProperty("server.servlet.context-path");
		if (path == null) {
			path = "";
		}
		String host = InetAddress.getLocalHost().getHostAddress();
		String appName = env.getProperty("spring.application.name");
		if (appName == null) {
			appName = "供电所业务智管助手";
		}
		File file = new File("file");
		if(!file.exists()){
			if(!file.mkdir()) log.error("file文件夹创建失败");
		}
		log.info("\n----------------------------------------------------------\n\t" +
						"Application '{}' is running! Access URLs:\n\t" +
						"Local: \t\thttp://localhost:{}{}\n\t" +
						"External: \thttp://{}:{}{}\n\t" +
						"Doc: \t\thttp://{}:{}{}/swagger-ui/index.html\n" +
						"----------------------------------------------------------",
				appName,
				port, path,
				host, port, path,
				host, port, path);
	}

}
