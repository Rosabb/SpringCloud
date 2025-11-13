package com.atguigu.springcloud.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    /**
     * 使用配置bean的方式定义一个网关路由，写一个路由构造器
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder routeLocatorBuilder){
        RouteLocatorBuilder.Builder routes = routeLocatorBuilder.routes();
        routes.route("id_payment_path_route",r->r.path("/guonei")
                .uri("http://news.baidu.com/guonei"))  //当访问http://localhost:9527/guonei时，映射到新闻网
                .build();
        return routes.build();
    }

    @Bean
    public RouteLocator customRouteLocator2(RouteLocatorBuilder routeLocatorBuilder){
        RouteLocatorBuilder.Builder routes = routeLocatorBuilder.routes();
        routes.route("id_payment_path_route2",r->r.path("/guoji")
                .uri("http://news.baidu.com/guoji"))  //当访问http://localhost:9527/guonei时，映射到新闻网
                .build();
        return routes.build();
    }
}
