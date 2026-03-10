import java.util.*;

public class MarketDSA {

    // INDIAN COMPANY DATA

    static String[] companies = {
            "Adani", "HDFC", "ICICI", "Infosys", "Reliance",
            "SBI", "TataMotors", "TCS", "Wipro"
    };

    static double[] prices = {
            2700, 1650, 1020, 1500, 2450,
            620, 850, 3600, 490
    };

    // CO1 - BINARY SEARCH

    static int binarySearch(String key) {

        String[] sorted = companies.clone();
        Arrays.sort(sorted);

        int low = 0;
        int high = sorted.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int cmp = sorted[mid].compareToIgnoreCase(key);

            if (cmp == 0)
                return mid;

            if (cmp < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    // CO2 - SINGLY LINKED LIST

    static class WatchNode {

        String company;
        WatchNode next;

        WatchNode(String c) {
            company = c;
        }
    }

    static WatchNode watchHead;

    static void addWatchlist(String company) {

        WatchNode newNode = new WatchNode(company);

        newNode.next = watchHead;
        watchHead = newNode;
    }

    static void showWatchlist() {

        WatchNode temp = watchHead;

        System.out.println("Watchlist:");

        while (temp != null) {

            System.out.println(temp.company);

            temp = temp.next;
        }
    }

    // CO3 - STACK

    static Stack<String> transactions = new Stack<>();

    // CO4 - HASHING

    static HashMap<String, Integer> portfolio = new HashMap<>();

    // CO5 - QUEUE

    static Queue<String> orders = new LinkedList<>();

    // CO6 - BINARY SEARCH TREE

    static class Node {

        String company;
        double price;

        Node left;
        Node right;

        Node(String c, double p) {

            company = c;
            price = p;
        }
    }

    static Node root;

    static Node insert(Node root, String c, double p) {

        if (root == null)
            return new Node(c, p);

        if (p < root.price)
            root.left = insert(root.left, c, p);
        else
            root.right = insert(root.right, c, p);

        return root;
    }

    static void inorder(Node root) {

        if (root != null) {

            inorder(root.left);

            System.out.println(root.company + " : ₹" + root.price);

            inorder(root.right);
        }
    }

    // MAIN SYSTEM

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Insert companies into BST
            for (int i = 0; i < companies.length; i++) {

                root = insert(root, companies[i], prices[i]);
            }

            while (true) {

            System.out.println("\n==== MARKET TREND ANALYSIS AND VISUALIZATION SYSTEM ====");

            System.out.println("1 View Companies");
            System.out.println("2 Search Company (Binary Search)");
            System.out.println("3 Buy Stock");
            System.out.println("4 Sell Stock");
            System.out.println("5 View Portfolio");
            System.out.println("6 Add to Watchlist");
            System.out.println("7 Show Watchlist");
            System.out.println("8 View Sorted Prices (BST)");
            System.out.println("9 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    for (int i = 0; i < companies.length; i++)
                        System.out.println(companies[i] + " ₹" + prices[i]);

                    break;

                case 2:

                    System.out.print("Enter company: ");
                    String name = sc.next();

                    int pos = binarySearch(name);

                    if (pos != -1)
                        System.out.println("Company found");
                    else
                        System.out.println("Company not found");

                    break;

                case 3:

                    System.out.print("Company: ");
                    String buy = sc.next();

                    System.out.print("Quantity: ");
                    int q = sc.nextInt();

                    portfolio.put(buy,
                            portfolio.getOrDefault(buy, 0) + q);

                    transactions.push("BUY " + buy);

                    orders.add("BUY ORDER " + buy);

                    break;

                case 4:

                    System.out.print("Company: ");
                    String sell = sc.next();

                    System.out.print("Quantity: ");
                    int s = sc.nextInt();

                    if (portfolio.containsKey(sell)) {

                        portfolio.put(sell,
                                portfolio.get(sell) - s);

                        transactions.push("SELL " + sell);
                    }

                    break;

                case 5:

                    System.out.println("Portfolio: " + portfolio);

                    break;

                case 6:

                    System.out.print("Add company to watchlist: ");

                    addWatchlist(sc.next());

                    break;

                case 7:

                    showWatchlist();

                    break;

                case 8:

                    System.out.println("Companies Sorted by Price:");

                    inorder(root);

                    break;

                case 9:

                    System.exit(0);
            }
            }
        }
    }
}