package com.lj.iot.device.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/*

        <dependency>
            <groupId>io.springfox</groupId>
            <artifactId>springfox-swagger2</artifactId>
            <version>2.9.2</version>
        </dependency>
        <dependency>
            <groupId>io.springfox</groupId>
            <artifactId>springfox-swagger-ui</artifactId>
            <version>2.9.2</version>
        </dependency>
		 <!-- 引入swagger-bootstrap-ui依赖包-->
        <dependency>
            <groupId>com.github.xiaoymin</groupId>
            <artifactId>swagger-bootstrap-ui</artifactId>
            <version>1.9.6</version>
        </dependency>
*/

@Configuration
@EnableSwagger2
@ConditionalOnProperty(name = "swagger.enabled", havingValue = "true")
public class SwaggerConfig {

    /*
      本地调试: http://localhost:8000/doc.html
      获取json:
           http://localhost:8000/v2/api-docs?group=app-API
           http://localhost:8000/v2/api-docs?group=hotel-app-API
           http://localhost:8000/v2/api-docs?group=open-API
    */

    @Bean({"authAPI"})
    public Docket createAppApi() {

        return new Docket(DocumentationType.SWAGGER_2)
                .groupName("auth-API")
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.lj.iot.api.hotel.web.auth"))
                .paths(PathSelectors.any())
                .build();
    }

    @Bean({"openAPI"})
    public Docket createWebApi() {

        return new Docket(DocumentationType.SWAGGER_2)
                .groupName("open-API")
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.lj.iot.api.hotel.web.open"))
                .paths(PathSelectors.any())
                .build();
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("hotel-app-api")
                .description("hotel-app-api")
                .termsOfServiceUrl("")
                .version("1.0")
                .build();
    }


}