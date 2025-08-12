package Pratice2;

public class shape {
    private String color= "blue";
    private boolean fill= true;

    public shape() {};

    public shape(String color, boolean fill) {
        this.color = color;
        this.fill = fill;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFill() {
        return fill;
    }

    public void setFill(boolean fill) {
        this.fill = fill;
    }
    public String toString() {
        return "Shape{" + "color=" + color + (isFill()? ", Fill" : ", no fill") + '}';
    }
}
