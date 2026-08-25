package com.Example.id;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args){
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Car mycar = (Car) context.getBean("car",Vehicle.class);
        mycar.SaveDataDatabese();
        Plane myplane = (Plane) context.getBean("plane");
        myplane.SaveDataDatabese();
    }
}
