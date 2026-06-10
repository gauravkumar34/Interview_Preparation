package LLD.Lectures.DesignPattern.Creational.Builder;

import java.util.List;

public class BurgerMeal {
    // Required Component
    private final String bunType;
    private final String pattyType;

    // Optionals Components
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String side;
    private final String drink;

    public BurgerMeal(BurgerBuilder builder){
        this.bunType = builder.bunType;
        this.pattyType = builder.pattyType;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.side = builder.side;
        this.drink = builder.drink;
    }

    @Override
    public String toString() {
        return "BurgerMeal{" +
                "bunType='" + bunType + '\'' +
                ", pattyType='" + pattyType + '\'' +
                ", hasCheese=" + hasCheese +
                ", toppings=" + toppings +
                ", side='" + side + '\'' +
                ", drink='" + drink + '\'' +
                '}';
    }

    // static nested Builder class
    public static class BurgerBuilder{
        private final String bunType;
        private final String pattyType;

        // Optionals Components
        private boolean hasCheese;
        private List<String> toppings;
        private String side;
        private String drink;

        public BurgerBuilder(String bunType, String pattyType){
            this.bunType = bunType;
            this.pattyType = pattyType;
        }

        // methods to set cheese
        public BurgerBuilder withCheese(boolean cheese){
            this.hasCheese = cheese;
            return this;
        }

        public BurgerBuilder withTopping(List<String> toppings){
            this.toppings = toppings;
            return this;
        }

        public BurgerBuilder withSide(String side){
            this.side = side;
            return this;
        }

        public BurgerBuilder withDrink(String drink){
            this.drink = drink;
            return this;
        }
        public BurgerMeal build(){
            return new BurgerMeal(this);
        }
    }
}
