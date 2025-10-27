// Parent class
class Animal {
    public void eat() {
        System.out.println("The animal is eating generic food.");
    }
}

// Child class inheriting from Animal and overriding the eat() method
class Dog extends Animal {
    @Override
    public void eat() {
        System.out.println("The dog is eating dog food.");
    }

    public void bark() {
        System.out.println("The dog barks.");
    }
}

public class Pract3 {
    public static void main(String[] args) {
        // Create an object of the Animal class
        Animal obj = new Animal();
        System.out.print("Generic Animal: ");
        obj.eat(); // Calls the eat() method of Animal

        // Create an object of the Dog class
        Dog myDog = new Dog();
        System.out.print("My Dog: ");
        myDog.eat(); // Calls the overridden eat() method of Dog
        myDog.bark(); // Calls the bark() method specific to Dog
    }
}
