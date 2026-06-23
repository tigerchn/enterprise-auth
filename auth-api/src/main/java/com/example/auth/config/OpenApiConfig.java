package com.example.auth.config;

import com.example.auth.common.constant.ApiDocConstants;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Enterprise Auth API")
                        .description("JDK21 + Spring Boot + Sa-Token + Knife4j 企业级权限认证 API")
                        .version("1.0.0")
                        .contact(new Contact().name("Enterprise Auth").email("admin@example.com"))
                        .license(new License().name("Apache 2.0")))
                // 分组菜单仅使用 Controller 上的 @Tag，勿在此重复声明 tags，否则 Knife4j 左侧菜单会重复
                .components(new Components().addSecuritySchemes(ApiDocConstants.SCHEME_NAME, buildSecurityScheme()))
                .addSecurityItem(new SecurityRequirement().addList(ApiDocConstants.SCHEME_NAME));
    }

    /**
     * APIKEY + Header：Authorize 显示参数 key「用户凭证」、参数名称「Authorization」。
     */
    private SecurityScheme buildSecurityScheme() {
        return new SecurityScheme()
                .type(SecurityScheme.Type.APIKEY)
                .in(SecurityScheme.In.HEADER)
                .name(ApiDocConstants.HEADER_NAME)
                .description(ApiDocConstants.SCHEME_DESCRIPTION);
    }
}
