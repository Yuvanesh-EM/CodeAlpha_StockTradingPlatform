import java.util.Scanner;

public class StockTrading {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 10000;
        int shares = 0;
        int price = 200;   // fixed stock price

        while (true) {
            System.out.println("\n==== STOCK TRADING MENU ====");
            System.out.println("1. View Stock Price");
            System.out.println("2. Buy Shares");
            System.out.println("3. Sell Shares");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Current Stock Price: $" + price);
            }

            else if (choice == 2) {
                System.out.print("Enter number of shares to buy: ");
                int buy = sc.nextInt();
                int cost = buy * price;

                if (cost <= balance) {
                    balance -= cost;
                    shares += buy;
                    System.out.println("Bought " + buy + " shares successfully.");
                } else {
                    System.out.println("Not enough balance!");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter number of shares to sell: ");
                int sell = sc.nextInt();

                if (sell <= shares) {
                    balance += sell * price;
                    shares -= sell;
                    System.out.println("Sold " + sell + " shares successfully.");
                } else {
                    System.out.println("You don't have enough shares!");
                }
            }

            else if (choice == 4) {
                System.out.println("\n---- PORTFOLIO ----");
                System.out.println("Available Balance: $" + balance);
                System.out.println("Shares Owned: " + shares);
            }

            else if (choice == 5) {
                System.out.println("Exiting program...");
                break;
            }

            else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
