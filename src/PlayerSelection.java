import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Task 1
        System.out.println("Enter the following player details");

        System.out.print("Name: ");
        String name = scanner.next();

        System.out.print("Age: ");
        int age = scanner.nextInt();

        System.out.print("Height (in meters): ");
        float height = scanner.nextFloat();

        System.out.print("Weight (in pounds): ");
        float weight = scanner.nextFloat();

        System.out.print("Jersey Number: ");
        int jerseyNumber = scanner.nextInt();

        // --- Task 2: Conversions ---
        final float POUND = 0.45359237f;
        final int METER = 100;

        float kilogram = weight * POUND;
        float centimeter = height * METER;

        // --- Task 3: Increment/Decrement demo ---
        int ageNextSeason = age + 1;       // simulate increment
        int jerseyAfterPenalty = jerseyNumber - 1; // simulate decrement

        // --- Task 4: Eligibility ---
        boolean eligibility = (age >= 18 && age <= 35 && kilogram < 90);
        boolean underageOrOverweight = (age < 18 || kilogram >= 90);
        boolean notEligible = !eligibility;

        // --- Task 5: Category ---
        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }

        // Task 7
        String position;
        switch (jerseyNumber) {
            case 1:
                position = "Goalkeeper";
                break;
            case 2:
            case 5:
                position = "Defender";
                break;
            case 6:
            case 8:
                position = "Midfielder";
                break;
            case 7:
            case 11:
                position = "Winger";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "Playmaker";
                break;
            default:
                position = "Player Position Not Known";
        }

        // Task 8
        String lineupDecision;
        if (category.equals("Prime Player")) {
            if (kilogram < 80) {
                lineupDecision = "Starting Lineup";
            } else {
                lineupDecision = "Bench (too heavy for starting)";
            }
        } else {
            lineupDecision = "Bench";
        }

        // Task 9
        String finalDecision = eligibility ? "Play" : "Rest";

        // Task 10
        System.out.println(" Player Report ");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Height: " + centimeter + " cm");
        System.out.println("Weight: " + kilogram + " kg");
        System.out.println("Jersey Number: " + jerseyNumber + " (After penalty: " + jerseyAfterPenalty + ")");
        System.out.println("Eligibility: " + (eligibility ? "Eligible" : "Not Eligible"));
        System.out.println("  OR check (underage/overweight): " + underageOrOverweight);
        System.out.println("  NOT check: " + notEligible);
        System.out.println("Category: " + category);
        System.out.println("Position: " + position);
        System.out.println("Lineup Decision: " + lineupDecision);
        System.out.println("Final Decision: " + finalDecision);

        scanner.close();
    }
}

