package com.eazybytes.demo;

import com.eazybytes.demo.beans.Vehicle;
import com.eazybytes.demo.config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoMainClass {
    static void main() {
        Vehicle vehicle = new Vehicle();
        vehicle.setName("Audi");

        System.out.println("Vehicle name from non-spring context is: " + vehicle.getName());

        var context = new AnnotationConfigApplicationContext(ProjectConfig.class);

        var veh = context.getBean(Vehicle.class);
        System.out.println("Vehicle name from Spring Context is: " + veh.getName());

        var msg = context.getBean(String.class);
        System.out.println("String value  from Spring Context is: " + msg);

        Integer num = context.getBean(Integer.class);
        System.out.println("Integer value  from Spring Context is: " + num);

    }
}
