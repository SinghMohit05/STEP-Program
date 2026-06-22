// File: GameBattle.java

public class GameBattle {

    // 1. Method with one parameter (int)
    public void attack(int damage) {
        System.out.println("Basic attack for " + damage + " points!");
    }

    // 2. Overloaded method with two parameters (int, String)
    public void attack(int damage, String weapon) {
        System.out.println("Attacking with " + weapon + " for " + damage + " points!");
    }

    // 3. Overloaded method for critical hits (int, String, boolean)
    public void attack(int damage, String weapon, boolean isCritical) {
        if (isCritical) {
            System.out.println("CRITICAL HIT! " + weapon + " deals " + (damage * 2) + " points!");
        } else {
            // Calls the previously defined attack method
            attack(damage, weapon);
        }
    }

    // 4. Overloaded method for team attacks (int, String[])
    public void attack(int damage, String[] teammates) {
        // String.join(", ", teammates) combines the array elements into a single string
        String team = String.join(", ", teammates);
        int totalDamage = damage * teammates.length;
        System.out.println("Team attack with " + team + " for " + totalDamage + " total damage!");
    }

    public static void main(String[] args) {
        // 1. Create a GameBattle object
        GameBattle battle = new GameBattle();

        System.out.println("--- Gaming Battle Simulation ---");
        
        // 2. Test all overloaded attack methods:
        // Basic attack with 50 damage
        battle.attack(50);

        // Sword attack with 75 damage
        battle.attack(75, "Sword");

        // Critical bow attack with 60 damage
        battle.attack(60, "Bow", true);
        
        // Non-critical staff attack
        battle.attack(40, "Staff", false);

        // Team attack with "Alice", "Bob" for 40 base damage
        String[] team = {"Alice", "Bob"};
        battle.attack(40, team);
        
        System.out.println("\n// The compiler correctly chose which 'attack' method to run based on the arguments provided.");
    }
}