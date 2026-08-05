package Example;

import org.springframework.stereotype.Component;

@Component
public class Square implements Shape{
    @Override
    public void getArea() {

        double c = 5;
        double area = c * c;
        System.out.println("the area of the Square : "+area);
    }
}
