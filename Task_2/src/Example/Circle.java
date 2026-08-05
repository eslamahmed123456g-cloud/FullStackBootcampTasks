package ioc.Example;

public class Circle implements Shape{
    private Draw2d draw2d;
    public Circle(Draw2d draw2d){
        this.draw2d = draw2d;
    }
    @Override
    public void draw2d() {
        draw2d.draw2d();

    }

    @Override
    public void draw3d() {


    }
}
