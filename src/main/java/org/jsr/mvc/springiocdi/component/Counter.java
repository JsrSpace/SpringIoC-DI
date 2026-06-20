package org.jsr.mvc.springiocdi.component;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Scope("prototype")
public class Counter {

    public Counter() {
        System.out.println("Counter created: " + this);
    }
}
