package com.atguigu.springcloud.controller;


import com.atguigu.springcloud.service.PaymentHystrixService;
import com.netflix.hystrix.contrib.javanica.annotation.DefaultProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@DefaultProperties(defaultFallback="global_Timeout_Handler")  //基于类的默认服务降级方法
public class OrderOpenFeignController {

    @Autowired
    private PaymentHystrixService paymentHystrixService;

    @GetMapping("/consumer/payment/hystrix/ok/{id}")
    public String paymenttHystrix_OK(@PathVariable("id") Integer id) {
        return paymentHystrixService.paymentInfo_OK(id);
    }

    @GetMapping(value = "/consumer/payment/hystrix/timeout/{id}")
    public String paymentHystrixTimeOut(@PathVariable("id") Integer id) {
        //客户端默认等待1秒钟
        return paymentHystrixService.paymentInfo_TimeOut(id);
    }

    /**
     * openfeign-ribbon 客户端一般默认等待1秒钟
     * 在支付服务侧,模拟暂停三秒
     *
     * @return
     */
//    这个是只能用于该方法的指定服务降级方法
//    @HystrixCommand(fallbackMethod="paymentInfo_Timeout_Handler",commandProperties = {
//            //8001设置自身调用超时时间峰值(自身加固)，降级的条件，该方法的线程响应时间超过3秒，就服务降级，去执行兜底函数
//            @HystrixProperty(name = "execution.isolation.thread.timeoutInMilliseconds",value = "5000")
//    })
   // @HystrixCommand //使用类全局服务降级方法
    @GetMapping(value = "/consumer/payment/global/timeout/{id}")
    public String paymentGlobalTimeOut(@PathVariable("id") Integer id) {
        //客户端默认等待1秒钟
        return paymentHystrixService.paymentInfo_TimeOut(id);
    }
    /**
     *  降级的函数 这个函数的参数一定要跟上面的函数一样
     */
    public String paymentInfo_Timeout_Handler(@PathVariable("id") Long id){
        return "我是80消费者，对方支付服务繁忙，请稍后再试\t"+"/(ㄒoㄒ)/~~"  ;
    }

    public String global_Timeout_Handler(){
        return "我是80消费者的全局服务降级方法，对方支付服务繁忙，请稍后再试\t"+"/(ㄒoㄒ)/~~"  ;
    }
}
