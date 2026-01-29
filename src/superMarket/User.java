package superMarket;

import java.util.Scanner;

public class User {

    public boolean wantsToPurchaseGrocery() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Do you want to checkout? (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.equals("y") || input.equals("yes")) {
            return true;
        }

        return false;
    }

    public String checkoutTheirGroceryList() {
        return("AAABBBCCCDDD");
    }
}
