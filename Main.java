import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        double budget = 1000;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter item name: ");
        String itemName = scanner.nextLine();

        System.out.print("Enter price of an unit: ");
        double unitPrice = scanner.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        scanner.close();

        if (quantity <= 0 || unitPrice < 0) {
            System.out.print("Please enter valid quantity and price\n");
            return;
        }

        double totalCost = unitPrice * quantity;

        System.out.printf("Bought Item : %s\n", itemName);

        if (totalCost <= budget) {

            System.out.printf("your total bill : %.2f \nRemain : %.2f\n", totalCost, budget - totalCost);
        } else {

            System.out.printf("you need to pay extra : %.2f\n", totalCost - budget);
        }

    }
}