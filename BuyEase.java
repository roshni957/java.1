import java.util.*;
import java.io.*;

public class BuyEase {

    static Scanner sc = new Scanner(System.in);

    // All registered users
    static HashMap<String, User> users = new HashMap<>();
    static User currentUser = null;

    // ---------- PRODUCT CLASS ----------
    static class Product {
        int id;
        String name;
        double price;
        int stock;

        Product(int id, String name, double price, int stock) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }
    }

    // ---------- CART ITEM ----------
    static class CartItem {
        Product product;
        int qty;

        CartItem(Product product, int qty) {
            this.product = product;
            this.qty = qty;
        }

        double total() {
            return product.price * qty;
        }
    }

    // ---------- USER CLASS ----------
    static class User {
        String username;
        ArrayList<CartItem> cart = new ArrayList<>();
        ArrayList<Product> wishlist = new ArrayList<>();
        ArrayList<String> friends = new ArrayList<>();
        ArrayList<String> incomingRequests = new ArrayList<>();
        ArrayList<String> notifications = new ArrayList<>();
        int loyaltyPoints = 0;

        User(String username) {
            this.username = username;
        }
    }

    // ---------- PRODUCTS ----------
    static Product[] mobiles = {
        new Product(1, "Samsung Galaxy S23", 70000, 5),
        new Product(2, "iPhone 14", 80000, 4),
        new Product(3, "Redmi Note 12", 20000, 10)
    };

    static Product[] mensWear = {
        new Product(1, "Formal Shirt", 1200, 10),
        new Product(2, "Jeans", 1500, 8),
        new Product(3, "Jacket", 2500, 5)
    };

    static Product[] womensWear = {
        new Product(4, "Dress", 2000, 7),
        new Product(5, "Skirt", 1200, 10),
        new Product(6, "Blouse", 1000, 12)
    };

    // ---------- MAIN ----------
    public static void main(String[] args) throws Exception {
        login();
        while (true) {
            homePage();
        }
    }

    // ---------- LOGIN ----------
    static void login() {
        System.out.println("===== BUYEASE LOGIN =====");
        System.out.print("Enter username: ");
        String username = sc.next();

        // Create user if new
        if (!users.containsKey(username)) {
            users.put(username, new User(username));
        }
        currentUser = users.get(username);

        // Show notifications if any
        if (!currentUser.notifications.isEmpty()) {
            System.out.println("\n--- NOTIFICATIONS ---");
            for (String n : currentUser.notifications) {
                System.out.println(n);
            }
            currentUser.notifications.clear();
        }

        System.out.println("Login Successful! Welcome " + currentUser.username);
    }

    // ---------- HOME PAGE ----------
    static void homePage() throws Exception {
        System.out.println("\n===== HOME PAGE =====");
        System.out.println("1. Fashion");
        System.out.println("2. Electronics");
        System.out.println("3. Home Appliances");
        System.out.println("4. Cart");
        System.out.println("5. Wishlist");
        System.out.println("6. Friends");
        System.out.println("7. Checkout");
        System.out.println("8. Logout");

        int choice = sc.nextInt();

        switch (choice) {
            case 1: fashionMenu(); break;
            case 2: electronicsMenu(); break;
            case 3: System.out.println("Home Appliances coming soon"); break;
            case 4: showCart(currentUser); break;
            case 5: showWishlist(currentUser); break;
            case 6: friendMenu(); break;
            case 7: checkoutAndPay(); break;
            case 8: login(); break;
            default: System.out.println("Invalid choice");
        }
    }

    // ---------- FASHION ----------
    static void fashionMenu() {
        System.out.println("\n--- FASHION ---");
        System.out.println("1. Men's Wear");
        System.out.println("2. Women's Wear");
        System.out.println("3. Back");

        int ch = sc.nextInt();
        if (ch == 1) showProducts(mensWear);
        else if (ch == 2) showProducts(womensWear);
    }

    // ---------- ELECTRONICS ----------
    static void electronicsMenu() {
        System.out.println("\n--- ELECTRONICS ---");
        System.out.println("1. Mobiles");
        System.out.println("2. Back");

        int ch = sc.nextInt();
        if (ch == 1) showProducts(mobiles);
    }

    // ---------- SHOW PRODUCTS ----------
    static void showProducts(Product[] products) {
        System.out.println("\nID  Product                 Price   Stock");
        for (Product p : products) {
            System.out.println(p.id + "   " + p.name + "   " + p.price + "   " + p.stock);
        }

        System.out.println("\n1. Add to Cart");
        System.out.println("2. Add to Wishlist");
        System.out.println("3. Share with Friend");
        System.out.println("4. Back");

        int ch = sc.nextInt();
        switch (ch) {
            case 1: addToCart(products); break;
            case 2: addToWishlist(products); break;
            case 3: shareProduct(products); break;
            default: break;
        }
    }

    // ---------- CART ----------
    static void addToCart(Product[] products) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();

        for (Product p : products) {
            if (p.id == id && qty <= p.stock && qty <= 5) {
                p.stock -= qty;
                currentUser.cart.add(new CartItem(p, qty));
                System.out.println("Product added to cart");
                return;
            }
        }
        System.out.println("Invalid product or stock issue");
    }

    static void showCart(User u) {
        if (u.cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        double total = 0;
        System.out.println("\n--- CART ---");
        for (CartItem c : u.cart) {
            System.out.println(c.product.name + " x " + c.qty + " = " + c.total());
            total += c.total();
        }
        System.out.println("Total Amount: " + total);
    }

    // ---------- WISHLIST ----------
    static void addToWishlist(Product[] products) {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        for (Product p : products) {
            if (p.id == id) {
                currentUser.wishlist.add(p);
                System.out.println("Product added to wishlist");
                return;
            }
        }
    }

    static void showWishlist(User u) {
        if (u.wishlist.isEmpty()) {
            System.out.println("Wishlist is empty");
            return;
        }
        System.out.println("\n--- WISHLIST ---");
        for (Product p : u.wishlist) {
            System.out.println(p.name + " - " + p.price);
        }
    }

    // ---------- FRIEND SYSTEM ----------
    static void friendMenu() {
        System.out.println("\n--- FRIENDS ---");
        System.out.println("1. Send Friend Request");
        System.out.println("2. View Friend Requests");
        System.out.println("3. View Friends");

        int ch = sc.nextInt();
        if (ch == 1) sendFriendRequest();
        else if (ch == 2) viewFriendRequests();
        else if (ch == 3) viewFriends();
    }

    static void sendFriendRequest() {
        System.out.print("Enter friend's username: ");
        String uname = sc.next();

        if (!users.containsKey(uname)) {
            users.put(uname, new User(uname)); // Create recipient if new
        }

        User recipient = users.get(uname);

        if (currentUser.friends.contains(uname)) {
            System.out.println("You are already friends with " + uname);
            return;
        }

        recipient.incomingRequests.add(currentUser.username);
        recipient.notifications.add("You received a friend request from " + currentUser.username);
        System.out.println("Friend request sent to " + uname);
    }

    static void viewFriendRequests() {
        if (currentUser.incomingRequests.isEmpty()) {
            System.out.println("No incoming friend requests");
            return;
        }

        System.out.println("\nIncoming Friend Requests:");
        for (String req : currentUser.incomingRequests) {
            System.out.println("- " + req);
        }

        System.out.print("Enter username to accept (0 to skip): ");
        String accept = sc.next();

        if (!accept.equals("0") && currentUser.incomingRequests.remove(accept)) {
            currentUser.friends.add(accept);
            users.get(accept).friends.add(currentUser.username);
            System.out.println("You are now friends with " + accept);
        }
    }

    static void viewFriends() {
        if (currentUser.friends.isEmpty()) {
            System.out.println("You have no friends");
            return;
        }
        System.out.println("Friends List:");
        for (String f : currentUser.friends) {
            System.out.println(f);
        }
    }

    static void shareProduct(Product[] products) {
        if (currentUser.friends.isEmpty()) {
            System.out.println("Add friends before sharing products");
            return;
        }

        System.out.print("Enter Product ID to share: ");
        int pid = sc.nextInt();
        System.out.print("Enter friend's username: ");
        String fname = sc.next();

        if (!currentUser.friends.contains(fname)) {
            System.out.println("You can only share with friends");
            return;
        }

        System.out.println("Product shared with " + fname);
        users.get(fname).notifications.add(currentUser.username + " shared a product with you");
    }

    // ---------- CHECKOUT ----------
    static void checkoutAndPay() throws Exception {
        if (currentUser.cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        double total = 0;
        for (CartItem c : currentUser.cart) total += c.total();

        currentUser.loyaltyPoints += (int)(total / 100) * 10;

        System.out.println("Final Amount to Pay: " + total);

System.out.println("\nSelect Payment Method:");
System.out.println("1. GPay");
System.out.println("2. UPI");
System.out.println("3. Card");
System.out.print("Enter choice: ");

int choice = sc.nextInt();
sc.nextLine(); // clear buffer

switch (choice) {
    case 1:
        System.out.print("Enter GPay number: ");
        String gpay = sc.nextLine();
        System.out.println("Processing GPay payment...");
        break;

    case 2:
        System.out.print("Enter UPI ID: ");
        String upi = sc.nextLine();
        System.out.println("Processing UPI payment...");
        break;

    case 3:
        System.out.print("Enter Card Number: ");
        String card = sc.nextLine();
        System.out.print("Enter CVV: ");
        String cvv = sc.nextLine();
        System.out.println("Processing Card payment...");
        break;

    default:
        System.out.println("Invalid payment option!");
        return;
}

System.out.println("Payment Successful");
        

        saveOrder(total);
        currentUser.cart.clear();
    }

    static void saveOrder(double amount) throws Exception {
        FileWriter fw = new FileWriter("orders.txt", true);
        fw.write("User: " + currentUser.username + ", Order Amount: " + amount + "\n");
        fw.close();
    }
}