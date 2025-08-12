import Pratice2.*;

import java.util.Arrays;
import java.util.Comparator;

public class app {
    public static void main(String[] args) {
//        Circle[] circle = new Circle[3];
//        circle[0] = new Circle(3.6);
//        circle[1] = new Circle();
//        circle[2] = new Circle(3.5, "red",false);
//
//        System.out.println("Pre-sorted");
//        for(Circle c : circle) {
//            System.out.println(c);
//        }
//        Comparator<Circle> cp = new CircleComparator() ;
//        Arrays.sort(circle,cp);
//
//        System.out.println("After - sorted");
//        for(Circle c : circle) {
//            System.out.println(c);

            Rectangle[] rectangle =  {
                new Rectangle(5.2, 6.7),
                new Rectangle(),
                new Rectangle(6.5, 3.9, "red", true)
            };
            Comparator<Rectangle> r = new RectangleComparator() ;
            Arrays.sort(rectangle,r);
            System.out.println("After - sorted");
            for(Rectangle r1 : rectangle){
                System.out.println(r1);
            }
        }
    }
