import java.util.HashMap;
import java.util.Scanner;

// Stock class stores stock symbol and current price
class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

// User class stores balance and portfolio information
class User {
    String name;
    double balance;

    // Portfolio stores stock symbol and quantity
    HashMap<String, Integer> portfolio = new HashMap<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Add purchased stocks to portfolio
    void buyStock(String symbol, int qty) {
        portfolio.put(symbol,
                portfolio.getOrDefault(symbol, 0) + qty);
    }

    // Sell stock if user owns enough shares
    boolean sellStock(String symbol, int qty) {

        if (!portfolio.containsKey(symbol) ||
                portfolio.get(symbol) < qty) {
            return false;
        }

        portfolio.put(symbol,
                portfolio.get(symbol) - qty);

        // Remove stock if quantity becomes zero
        if (portfolio.get(symbol) == 0) {
            portfolio.remove(symbol);
        }

        return true;
    }

    // Display all stocks owned by the user
    void showPortfolio() {

        System.out.println("\n----- Portfolio -----");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks owned.");
            return;
        }

        for (String stock : portfolio.keySet()) {
            System.out.println(stock + " : "
                    + portfolio.get(stock) + " shares");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create user with starting balance
        User user = new User("Ali", 10000);

        // Available stocks in market
        Stock apple = new Stock("AAPL", 180);
        Stock tesla = new Stock("TSLA", 220);
        Stock google = new Stock("GOOG", 140);

        // Stores buy/sell transaction history
        StringBuilder history = new StringBuilder();

        while (true) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    // Display current market prices
                    System.out.println("\nMarket Data");
                    System.out.println(apple.symbol + " : $" + apple.price);
                    System.out.println(tesla.symbol + " : $" + tesla.price);
                    System.out.println(google.symbol + " : $" + google.price);

                    break;

                case 2:

                    System.out.print("Enter Symbol (AAPL/TSLA/GOOG): ");
                    String buySymbol = sc.next().toUpperCase();

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    double buyPrice = 0;

                    // Find selected stock price
                    if (buySymbol.equals("AAPL"))
                        buyPrice = apple.price;
                    else if (buySymbol.equals("TSLA"))
                        buyPrice = tesla.price;
                    else if (buySymbol.equals("GOOG"))
                        buyPrice = google.price;
                    else {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    double totalCost = buyPrice * buyQty;

                    // Check balance before purchase
                    if (user.balance >= totalCost) {

                        user.balance -= totalCost;

                        user.buyStock(buySymbol, buyQty);

                        history.append("Bought ")
                                .append(buyQty)
                                .append(" shares of ")
                                .append(buySymbol)
                                .append("\n");

                        System.out.println("Stock Purchased!");
                    } else {
                        System.out.println("Insufficient Balance!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    double sellPrice = 0;

                    // Find stock selling price
                    if (sellSymbol.equals("AAPL"))
                        sellPrice = apple.price;
                    else if (sellSymbol.equals("TSLA"))
                        sellPrice = tesla.price;
                    else if (sellSymbol.equals("GOOG"))
                        sellPrice = google.price;
                    else {
                        System.out.println("Invalid Stock!");
                        break;
                    }

                    // Sell only if user owns enough shares
                    if (user.sellStock(sellSymbol, sellQty)) {

                        double amount = sellPrice * sellQty;

                        user.balance += amount;

                        history.append("Sold ")
                                .append(sellQty)
                                .append(" shares of ")
                                .append(sellSymbol)
                                .append("\n");

                        System.out.println("Stock Sold!");
                    } else {
                        System.out.println("Not enough shares!");
                    }

                    break;

                case 4:

                    // Show portfolio holdings
                    user.showPortfolio();
                    break;

                case 5:

                    // Show available balance
                    System.out.println("Balance: $" + user.balance);
                    break;

                case 6:

                    // Display transaction history
                    System.out.println("\nTransaction History");

                    if (history.length() == 0)
                        System.out.println("No transactions.");
                    else
                        System.out.println(history);

                    break;

                case 7:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
