package com.ite.yuma.springlab1beanobject.Coffee;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Setter
@Getter
@Component
@Scope("prototype")
public class MyCoffeeBean {
    private String code;
    private String name;
    private Double price;
    private boolean isAvailable;
}
