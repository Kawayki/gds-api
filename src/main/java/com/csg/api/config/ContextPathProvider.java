package com.csg.api.config;

import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ContextPathProvider {

    @Autowired
    private Environment env;

    public String getContextPath() {
        return env.getProperty("server.servlet.context-path");
    }
}
