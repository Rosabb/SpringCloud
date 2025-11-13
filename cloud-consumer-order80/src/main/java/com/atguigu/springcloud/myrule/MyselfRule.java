package com.atguigu.springcloud.myrule;

import com.netflix.loadbalancer.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyselfRule {
    //不能被componentScan扫描，就要用configure + bean注册
    @Bean
    public IRule myRule() {
        new RoundRobinRule();  //轮询,Ribbon默认是这个
        new RetryRule();  //重试（轮询基础上）
        new WeightedResponseTimeRule(); //响应时间权重
        new BestAvailableRule();   //最佳可用（并发最小）
        new AvailabilityFilteringRule();  //过滤故障（并发最小）
        new ZoneAvoidanceRule();  //同区域
        return new RandomRule();  //返回随机负载均衡算法的对象
    }
}