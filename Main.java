import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("       RadioButtonDemo (Console)");
        System.out.println("========================================");
        System.out.println("Select your favorite pet:");
        System.out.println("1. Bird");
        System.out.println("2. Cat");
        System.out.println("3. Dog");
        System.out.println("4. Rabbit");
        System.out.println("5. Pig");
        System.out.print("Enter number (1-5): ");

        int choice = input.nextInt();
        String pet;

        
        if (choice == 1) {
            pet = "Bird";
        } else if (choice == 2) {
            pet = "Cat";
        } else if (choice == 3) {
            pet = "Dog";
        } else if (choice == 4) {
            pet = "Rabbit";
        } else if (choice == 5) {
            pet = "Pig";
        } else {
            pet = "Invalid choice";
        }

        System.out.println("----------------------------------------");
        if (!pet.equals("Invalid choice")) {
            System.out.println("You selected: " + pet);
        } else {
            System.out.println("⚠️ Please enter a valid number between 1 and 5.");
        }
        System.out.println("========================================");
    }
}
