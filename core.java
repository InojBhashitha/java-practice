import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        double budget = 1000;
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter item name: ");
        String itemName = scanner.nextLine();

        System.out.printf("Enter price of an unit: ");
        double unitPrice = scanner.nextDouble();

        System.out.printf("Enter Quantity: ");
        int quantity = scanner.nextInt();

        scanner.close();

        double totalCost = unitPrice * quantity;

        if (quantity <= 0 || unitPrice < 0) {
            System.out.printf("Please enter valid quantity and price\n");
            System.exit(0);
        }

        if (totalCost < budget) {
            System.out.printf("your total bill : %.2f \nRemain : %.2f\n", totalCost, budget - totalCost);
        } else if (totalCost == budget) {
            System.out.printf("your total bill : %.2f \nRemain : %.2f\n", totalCost, budget - totalCost);
        } else {
            System.out.printf("you need to pay extra : %.2f\n", totalCost - budget);
        }

    }
}