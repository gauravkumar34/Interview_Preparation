package LLD.Lectures.DesignPattern.Creational.Builder;

import java.util.Arrays;
import java.util.List;

public class BurgerMain {

    public static void main(String[] args) {
        BurgerMeal plainBurger = new BurgerMeal.BurgerBuilder("wheat", "veg").build();

        BurgerMeal burgerWithCheese = new BurgerMeal.BurgerBuilder("wheat","veg")
                .withCheese(true).build();
        // Fully loaded burger
        List<String> toppings = Arrays.asList("lettuce", "onion", "jalapeno");
        BurgerMeal loadedBurger = new BurgerMeal.BurgerBuilder("multigrain", "chicken")
                .withCheese(true)
                .withTopping(toppings)
                .withSide("fries")
                .withDrink("coke")
                .build();
        System.out.println(loadedBurger.toString());
    }
}
