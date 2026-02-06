package Stream.abstracts;

    abstract class Animal {
        String name;

        // Abstract method (no body)
        abstract void makeSound();

        // Concrete method
        void sleep() {
            System.out.println(name + " is sleeping.");
        }
    }
class Dog extends Animal {
    Dog(String name) {
        this.name = name;
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}
public class Abstractions {
    public static void main(String[] args) {
        // Animal a = new Animal(); ❌ Cannot instantiate abstract class
        Dog dog = new Dog("Buddy");
        dog.makeSound(); // Buddy says: Woof!
        dog.sleep();     // Buddy is sleeping.
    }
}

