package com.ite.yuma.springlab1beanobject.Coffee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MyCoffeeBeanController {

    // 1. Declare reference dependency
    private final MyCoffeeBean coffeeBean1;
    private final MyCoffeeBean coffeeBean2;
    private final MyCoffeeBean coffeeBean3;
    // Optional dependency no final Keyword(inject use setter)
    private  MyCoffeeBean coffeeBean4;

    //@Autowire is used on setter for inject bean
    @Autowired
    public void setCoffeeBean4(@Qualifier("Mango-coffee") MyCoffeeBean coffeeBean4) {
        this.coffeeBean4 = coffeeBean4;
    }

    // Inject Dependency(Required)
    public MyCoffeeBeanController(@Qualifier("Coconut-coffee") MyCoffeeBean coffeeBean1,
                                  @Qualifier("Ilate-coffee") MyCoffeeBean coffeeBean2,
                                  @Qualifier("matcha-coffee") MyCoffeeBean coffeeBean3) {
        this.coffeeBean1 = coffeeBean1;
        this.coffeeBean2 = coffeeBean2;
        this.coffeeBean3 = coffeeBean3;
    }

    @GetMapping("/api/coffees")
//    public Map<String, Object> getCoffeesCode() {
//
//        return Map.of(
//                "001", coffeeBean1,
//                "002", coffeeBean2,
//                "003", coffeeBean3,
//                "004", coffeeBean4
//        );
//
//    }
    public Map<String, Object> getCoffeesName() {
        return Map.of(
                "coffee1",coffeeBean1,
                "coffee2", coffeeBean2,
                "coffee3", coffeeBean3,
                "coffee4", coffeeBean4

        );
    }


}
