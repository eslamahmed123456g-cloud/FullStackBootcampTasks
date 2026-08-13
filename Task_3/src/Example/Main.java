package Example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args){
        ApplicationContext context =new  AnnotationConfigApplicationContext("com.Example");
        Shape circle = (Shape) context.getBean("circle",Shape.class);
        Shape square = (Shape) context.getBean("square",Shape.class);
        circle.getArea();
        square.getArea();
    }
}
