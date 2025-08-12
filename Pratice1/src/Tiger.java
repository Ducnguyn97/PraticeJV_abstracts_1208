package Pratice1.src;

public class Tiger extends Animal implements Edible {
    @Override
    public String MakeSound() {
        return "Tiger: roarrr";
    }
    @Override
    public String howtoEat() {
        return "could be fried";
    }

}
