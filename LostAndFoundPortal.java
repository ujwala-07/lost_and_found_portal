
import java.util.ArrayList;
import java.util.Scanner;

class Item {
    int id;
    String name;
    String description;
    String location;
    String type;
    String contact;
    String date;

    Item(int id, String name, String description,
         String location, String type, String contact,
         String date) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.location = location;
        this.type = type;
        this.contact = contact;
        this.date = date;
    }

    void displayItem() {
        System.out.println("\nItem ID: " + id);
        System.out.println("Item Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Location: " + location);
        System.out.println("Type: " + type);
        System.out.println("Contact: " + contact);
        System.out.println("Date: " + date);
        System.out.println("--------------------------");
    }
}

public class LostAndFoundPortal {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Item> items = new ArrayList<>();

    static int itemId = 1;

    public static void reportItem(String type) {

        System.out.println("\nEnter Item Name:");
        String name = sc.nextLine();

        System.out.println("Enter Description:");
        String description = sc.nextLine();

        System.out.println("Enter Location:");
        String location = sc.nextLine();

        System.out.println("Enter Contact Number:");
        String contact = sc.nextLine();

        System.out.println("Enter Date (DD-MM-YYYY):");
        String date = sc.nextLine();

        Item item = new Item(
            itemId++, name, description,
            location, type, contact, date
        );

        items.add(item);

        System.out.println("\nItem reported successfully!");
    }

    public static void viewItems() {

        if (items.isEmpty()) {
            System.out.println("\nNo items available.");
            return;
        }

        System.out.println("\n===== ALL ITEMS =====");

        for (Item item : items) {
            item.displayItem();
        }
    }

    public static void searchItem() {

        System.out.println("\nEnter Item Name to Search:");
        String search = sc.nextLine();

        boolean found = false;

        for (Item item : items) {

            if (item.name.toLowerCase()
                    .contains(search.toLowerCase())) {

                item.displayItem();
                found = true;
            }
        }

        if (!found) {
            System.out.println("\nItem not found!");
        }
    }

    // Delete Item Feature
    public static void deleteItem() {

        System.out.println("\nEnter Item ID to Delete:");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Item item : items) {

            if (item.id == id) {
                items.remove(item);
                System.out.println("\nItem deleted successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nItem ID not found!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     LOST AND FOUND PORTAL");
            System.out.println("================================");

            System.out.println("1. Report Lost Item");
            System.out.println("2. Report Found Item");
            System.out.println("3. View All Items");
            System.out.println("4. Search Item");
            System.out.println("5. Delete Item");
            System.out.println("6. Exit");

            System.out.println("\nEnter Your Choice:");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    reportItem("LOST");
                    break;

                case 2:
                    reportItem("FOUND");
                    break;

                case 3:
                    viewItems();
                    break;

                case 4:
                    searchItem();
                    break;

                case 5:
                    deleteItem();
                    break;

                case 6:
                    System.out.println(
                        "\nThank you for using Lost and Found Portal!"
                    );
                    break;

                default:
                    System.out.println("\nInvalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
