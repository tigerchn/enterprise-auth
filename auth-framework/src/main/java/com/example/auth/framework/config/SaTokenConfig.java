package com.example.auth.framework.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SaTokenConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor(handle -> SaRouter.match("/**")
                        .notMatch(
                                "/api/auth/login",
                                "/actuator/health",
                                "/doc.html",
                                "/webjars/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/v3/swagger-ui/**",
                                "/v3/swagger-ui.html",
                                "/swagger-resources/**",
                                "/favicon.ico",
                                "/h2-console/**",
                                "/error"
                        )
                        .check(r -> StpUtil.checkLogin())))
                .addPathPatterns("/**");
    }
}
