// File: FoodDelivery.java

// Base class
class Restaurant {
    protected String name;

    public Restaurant(String name) {
        this.name = name;
    }

    public void prepareFood() {
        System.out.println(name + " is preparing generic food.");
    }

    public void estimateTime() {
        System.out.println("Estimated time: 30 minutes");
    }
}

// Subclass 1
class PizzaPlace extends Restaurant {
    public PizzaPlace(String name) {
        super(name);
    }

    @Override
    public void prepareFood() {
        System.out.println(name + " is making a delicious pizza with fresh toppings!");
    }

    @Override
    public void estimateTime() {
        System.out.println("Pizza ready in 20 minutes!");
    }
}

// Subclass 2
class SushiBar extends Restaurant {
    public SushiBar(String name) {
        super(name);
    }

    @Override
    public void prepareFood() {
        System.out.println(name + " is crafting fresh sushi with precision!");
    }

    @Override
    public void estimateTime() {
        System.out.println("Sushi will be ready in 25 minutes!");
    }
}

public class FoodDelivery {
    public static void main(String[] args) {
        System.out.println("--- Dynamic Food Ordering System ---");
        
        // 1. Create a Restaurant reference variable
        Restaurant currentOrder;

        // 2. Assign a new PizzaPlace object to it
        System.out.println("\nOrdering from a Pizza Place...");
        currentOrder = new PizzaPlace("Mario's Pizza");

        // 3. Call methods - the PizzaPlace versions are executed
        currentOrder.prepareFood();
        currentOrder.estimateTime();

        // 4. Reassign the same reference to a new SushiBar object
        System.out.println("\nOrdering from a Sushi Bar...");
        currentOrder = new SushiBar("Tokyo Sushi");

        // 5. Call the same methods again - now the SushiBar versions are executed
        currentOrder.prepareFood();
        currentOrder.estimateTime();
        
        System.out.println("\n// 6. Explanation: The JVM checks the actual object type that 'currentOrder' points to at runtime.");
        System.out.println("// It then calls the overridden method from that specific object's class (PizzaPlace or SushiBar), not the Restaurant class.");
    }
}