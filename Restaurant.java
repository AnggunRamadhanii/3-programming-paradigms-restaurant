import java.util.*;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Restaurant {
    private List<MenuItem> menu;
    private List<MenuItem> orders;

    public Restaurant() {
        menu = new ArrayList<>();
        orders = new ArrayList<>();
        menu.add(new MenuItem("Burger", 5.99));
        menu.add(new MenuItem("Pizza", 8.99));
        menu.add(new MenuItem("Salad", 4.99));
    }

    public void displayMenu() {
        System.out.println("\nMenu:");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).name + " $" + menu.get(i).price);
        }
    }

    public void takeOrder() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            displayMenu();
            System.out.print("Enter the number of the item to order (0 to finish): ");
            int choice = scanner.nextInt();
            if (choice == 0) break;

            if (choice > 0 && choice <= menu.size()) {
                orders.add(menu.get(choice - 1));
                System.out.println(menu.get(choice - 1).name + " added to your order.");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    public void displayOrder() {
        double total = 0.0;
        System.out.println("\nYour Order:");
        for (MenuItem item : orders) {
            System.out.println(item.name);
            total += item.price;
        }
        System.out.println("Total: $" + total);
    }

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();
        restaurant.takeOrder();
        restaurant.displayOrder();
    }
}