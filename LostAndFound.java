import java.util.ArrayList;
import java.util.Scanner;

class Item {

    String name;
    String location;
    String type;

    Item(String name, String location, String type) {
        this.name = name;
        this.location = location;
        this.type = type;
    }
}

public class LostAndFound {

    static ArrayList<Item> items = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {

            System.out.println("\n===== Lost & Found System =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Delete Item");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addItem(sc);
                    break;

                case 2:
                    viewItems();
                    break;

                case 3:
                    deleteItem();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addItem(Scanner sc) {

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Type (Lost/Found): ");
        String type = sc.nextLine();

        Item item = new Item(name, location, type);

        items.add(item);

        System.out.println("Item added successfully!");
    }

    static void viewItems() {

        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }

        System.out.println("\n--- Item List ---");

        for (Item item : items) {

            System.out.println("Name: " + item.name);
            System.out.println("Location: " + item.location);
            System.out.println("Type: " + item.type);
            System.out.println("-------------------");
        }
    }

    static void deleteItem() {

        if (items.isEmpty()) {
            System.out.println("No items to delete.");
            return;
        }

        items.remove(0);

        System.out.println("First item deleted successfully!");
    }
}