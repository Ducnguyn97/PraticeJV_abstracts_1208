package Pratice2;

public class Triangle extends shape{
     private double a;
     private double b;
     private double c;

     public Triangle(){};

     public Triangle (double a, double b, double c){
         this.a = a;
         this.b = b;
         this.c = c;
     }

     public Triangle(double a, double b, double c, String color, boolean fill){
         super(color, fill);
         this.a = a;
         this.b = b;
         this.c = c;
     }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }
    public double getPerimeter(){
         return (a + b + c)/2;
    }
    public double getArea(){
         return Math.sqrt(getPerimeter()*(getPerimeter()-a)*(getPerimeter()-b)*(getPerimeter()-c));
    }
    @Override
    public String toString(){
        return "A Triangle with side"
                + getA() + getB()+ getC()
                + ", which is a subclass of "
                + super.toString();
    }
}
