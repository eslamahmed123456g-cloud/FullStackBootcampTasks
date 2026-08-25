package com.Example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        shape circle = (shape) context.getBean("circle",shape.class);

        circle.draw();
    }
}
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        shape circle = (shape) context.getBean("circle",shape.class);

        circle.draw();
    }
}
