package Example;

import org.springframework.stereotype.Component;
@Component("circle")
public class Circle implements Shape{
    @Override
    public void getArea() {
        double r = 3;
        double area =Math.PI* r * r;
        System.out.println("the area of the Circle : "+area);
    }

    }

