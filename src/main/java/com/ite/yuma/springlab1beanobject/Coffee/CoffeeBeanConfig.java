package com.ite.yuma.springlab1beanobject.Coffee;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CoffeeBeanConfig {

    @Bean(name = "Coconut-coffee")
    public MyCoffeeBean coffeeBean1() {
        MyCoffeeBean coffeeBean = new MyCoffeeBean();
        coffeeBean.setAvailable(true);
        coffeeBean.setCode("001");
        coffeeBean.setName("Coconut-coffee");
        coffeeBean.setPrice(1.12);
        return coffeeBean;
    }

    @Bean(name = "Ilate-coffee")
    public MyCoffeeBean coffeeBean2() {
        MyCoffeeBean coffeeBean2 = new MyCoffeeBean();
        coffeeBean2.setAvailable(true);
        coffeeBean2.setCode("002");
        coffeeBean2.setName("Ilate-coffee");
        coffeeBean2.setPrice(1.15);
        return coffeeBean2;
    }

    @Bean(name = "matcha-coffee")
    public MyCoffeeBean coffeeBean3() {
        MyCoffeeBean coffeeBean3 = new MyCoffeeBean();
        coffeeBean3.setAvailable(true);
        coffeeBean3.setCode("003");
        coffeeBean3.setName("matcha-coffee");
        coffeeBean3.setPrice(1.05);
        return coffeeBean3;
    }
    @Bean(name = "Mango-coffee")
    public MyCoffeeBean coffeeBean4() {
        MyCoffeeBean coffeeBean4 = new MyCoffeeBean();
        coffeeBean4.setAvailable(true);
        coffeeBean4.setCode("004");
        coffeeBean4.setName("Mango-coffee");
        coffeeBean4.setPrice(1.10);
        return coffeeBean4;
    }

}
