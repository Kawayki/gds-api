package com.csg.api.shiro;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(
        prefix = "shiro"
)
public class ShiroProperties {
    /**
     * session过期时间（分钟），默认30
     */
    private int expireTime = 1800;

    private long timeout = 1800;
    /**
     * 登陆API
     */
    private String loginUrl;
    /**
     * 登出API
     */
    private String logoutUrl;
    /**
     * 未授权时的登录页面
     */
    private String unauthorizedUrl;
    /**
     * 免验证的url
     */
    private String[] anonUrls = new String[0];
    /**
     * 需要登录的url
     */
    private String[] authUrls = new String[0];

    public ShiroProperties() {
    }
}
