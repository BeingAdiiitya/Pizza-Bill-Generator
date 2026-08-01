import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("  🍕 WELCOME TO PIZZA BILL GENERATOR  ");
        System.out.println("====================================");
        System.out.println("1. Veg Pizza (₹300)");
        System.out.println("2. Non-Veg Pizza (₹400)");
        System.out.print("Choose Pizza Type (1/2): ");
        
        int typeChoice = scanner.nextInt();
        boolean isVeg = (typeChoice == 1);

        Pizza pizza = new Pizza(isVeg);

        System.out.print("Add Extra Cheese? (1 for Yes, 0 for No): ");
        if (scanner.nextInt() == 1) {
            pizza.addExtraCheese();
        }

        System.out.print("Add Extra Toppings? (1 for Yes, 0 for No): ");
        if (scanner.nextInt() == 1) {
            pizza.addExtraToppings();
        }

        System.out.print("Takeaway Packaging? (1 for Yes, 0 for No): ");
        if (scanner.nextInt() == 1) {
            pizza.optForTakeaway();
        }

        System.out.println("\n------------------------------------");
        pizza.getBill();
        System.out.println("------------------------------------");

        scanner.close();
    }
}