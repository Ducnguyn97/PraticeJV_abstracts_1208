package Pratice1.src;

public class Chicken extends Animal implements Edible {
    @Override
    public String MakeSound() {
        return "Chicken: cluck-cluck";
    }

    @Override
    public String howtoEat() {
        return "could be fried";
    }
}
