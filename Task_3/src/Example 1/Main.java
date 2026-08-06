package Example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args){
       ClassPathXmlApplicationContext context = new  ClassPathXmlApplicationContext("applicationContext.xml");
        Shape circle1 = (Shape) context.getBean("circle",Shape.class);
        Shape square1 = (Shape) context.getBean("square",Shape.class);
        circle1.draw2d();
        square1.draw3d();

        System.out.println("----اختبار scope----");
        Shape circle2 = (Shape) context.getBean("circle",Shape.class);
        Shape square2 = (Shape) context.getBean("square",Shape.class);
        System.out.println("-----singletone-----");
        System.out.println("value = " + (circle1 == circle2));
        System.out.println("-----prototype-----");
        System.out.println("value = " + (square1 == square2));
       context.close();
    }
}
