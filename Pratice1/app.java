package Pratice1;

import Pratice1.src.*;

public class app {
    public static void main(String[] args) {
        Fruit[] fruit = new Fruit[2];
        fruit[0] = new Apple();
        fruit[1] = new Orange();

        for(Fruit f : fruit){
            System.out.println(f.howtoEat());
        }
        Animal [] animals = new Animal[2];
        animals[0] = new Chicken();
        animals[1] = new Tiger();
        for(Animal animal : animals){
            System.out.println(animal.MakeSound());
            if (animal instanceof Chicken){
                Edible edible = (Chicken) animal;
                System.out.println(edible.howtoEat());
            }
        }
    }
}
