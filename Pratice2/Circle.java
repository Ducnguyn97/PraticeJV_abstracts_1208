package Pratice2;

import java.awt.*;

public class Circle extends shape {
    private double radius =1.0;

    public Circle() {};

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean fill) {
        super(color, fill);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    public double getArea(){
        return Math.PI*Math.pow(radius,2);
    }
    public double getPerimeter(){
        return 2*Math.PI*this.radius;
    }
    public String toString() {
        return "A circle with radius " + radius + ", which is a subclass of "+ super.toString() ;
    }
}
