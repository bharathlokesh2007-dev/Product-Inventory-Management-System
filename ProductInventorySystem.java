import java.util.*;

public class ProductInventorySystem {
    static HashMap<Integer, Integer> inventory = new HashMap<>();
    static HashMap<Integer, String> productNames = new HashMap<>();
    static HashMap<Integer, String> productCategories = new HashMap<>();
    static HashMap<Integer, Double> productPrices = new HashMap<>();
    static HashSet<String> categories = new HashSet<>();
    static LinkedHashSet<String> recentProducts = new LinkedHashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayAllProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateQuantity();
                    break;
                case 5:
                    sellProduct();
                    break;
                case 6:
                    removeProduct();
                    break;
                case 7:
                    addCategory();
                    break;
                case 8:
                    displayUniqueCategories();
                    break;
                case 9:
                    displaySortedCategories();
                    break;
                case 10:
                    displayRecentProducts();
                    break;
                case 11:
                    generateInventoryReport();
                    break;
                case 12:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("       PRODUCT INVENTORY SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Product");
        System.out.println("2. Display All Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product Quantity");
        System.out.println("5. Sell Product");
        System.out.println("6. Remove Product");
        System.out.println("7. Add Product Category");
        System.out.println("8. Display Unique Categories");
        System.out.println("9. Display Sorted Categories");
        System.out.println("10. Display Recently Added Products");
        System.out.println("11. Generate Inventory Report");
        System.out.println("12. Exit");
        System.out.print("\nEnter Your Choice: ");
    }

    static void addProduct() {
        System.out.print("Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (inventory.containsKey(id)) {
            System.out.println("Error: Duplicate Product ID.");
            return;
        }
        System.out.print("Product Name: ");
        String name = sc.nextLine();
        System.out.print("Category: ");
        String category = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        if (price < 0 || qty < 0) {
            System.out.println("Error: Price and quantity must be non-negative.");
            return;
        }
        inventory.put(id, qty);
        productNames.put(id, name);
        productCategories.put(id, category);
        productPrices.put(id, price);
        categories.add(category);
        recentProducts.add(name);
        System.out.println("Product Added Successfully!");
    }

    static void displayAllProducts() {
        if (inventory.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        System.out.println("---------- PRODUCT INVENTORY ----------");
        System.out.printf("%-8s %-15s %-15s %-10s %-10s%n", "ID", "Product", "Category", "Price", "Quantity");
        for (Integer id : inventory.keySet()) {
            System.out.printf("%-8d %-15s %-15s %-10.2f %-10d%n",
                    id,
                    productNames.get(id),
                    productCategories.get(id),
                    productPrices.get(id),
                    inventory.get(id));
        }
        System.out.println("Total Products: " + inventory.size());
    }

    static void searchProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        if (!inventory.containsKey(id)) {
            System.out.println("Product not found!");
            return;
        }
        System.out.println("Product Name: " + productNames.get(id));
        System.out.println("Category: " + productCategories.get(id));
        System.out.println("Price: " + productPrices.get(id));
        System.out.println("Available Quantity: " + inventory.get(id));
    }

    static void updateQuantity() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        if (!inventory.containsKey(id)) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Enter Quantity to Add: ");
        int addQty = sc.nextInt();
        if (addQty <= 0) {
            System.out.println("Error: Quantity to add must be positive.");
            return;
        }
        inventory.put(id, inventory.get(id) + addQty);
        System.out.println("Stock Updated Successfully! New Quantity: " + inventory.get(id));
    }

    static void sellProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        if (!inventory.containsKey(id)) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Enter Quantity Sold: ");
        int sold = sc.nextInt();
        int available = inventory.get(id);
        if (sold <= 0 || sold > available) {
            System.out.println("Error: Insufficient stock (Available: " + available + ")");
            return;
        }
        inventory.put(id, available - sold);
        System.out.println("Sale Completed Successfully!");
        System.out.println("Product ID: " + id + " | Remaining Quantity: " + inventory.get(id));
    }

    static void removeProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        if (!inventory.containsKey(id)) {
            System.out.println("Product not found!");
            return;
        }
        String name = productNames.get(id);
        inventory.remove(id);
        productNames.remove(id);
        productCategories.remove(id);
        productPrices.remove(id);
        recentProducts.remove(name);
        System.out.println("Product Removed Successfully!");
    }

    static void addCategory() {
        System.out.print("Enter Category Name: ");
        String category = sc.nextLine();
        if (categories.add(category)) {
            System.out.println("Category Added Successfully!");
        } else {
            System.out.println("Category already exists!");
        }
    }

    static void displayUniqueCategories() {
        System.out.println("--------- PRODUCT CATEGORIES ---------");
        for (String cat : categories) {
            System.out.println(cat);
        }
        System.out.println("Total Unique Categories: " + categories.size());
    }

    static void displaySortedCategories() {
        if (categories.isEmpty()) {
            System.out.println("No categories available.");
            return;
        }
        TreeSet<String> sorted = new TreeSet<>(categories);
        System.out.println("--------- SORTED CATEGORIES ----------");
        for (String cat : sorted) {
            System.out.println(cat);
        }
        System.out.println("First Category: " + sorted.first());
        System.out.println("Last Category: " + sorted.last());
        System.out.println("Descending Order: " + sorted.descendingSet());
    }

    static void displayRecentProducts() {
        System.out.println("------ RECENTLY ADDED PRODUCTS -------");
        for (String name : recentProducts) {
            System.out.println(name);
        }
    }

    static void generateInventoryReport() {
        displayAllProducts();
        int totalUnits = 0, maxQty = -1, maxId = -1;
        List<Integer> lowStockIds = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : inventory.entrySet()) {
            int id = entry.getKey();
            int qty = entry.getValue();
            totalUnits += qty;
            if (qty < 5) lowStockIds.add(id);
            if (qty > maxQty) {
                maxQty = qty;
                maxId = id;
            }
        }
        System.out.println("Low Stock Products (< 5): " + lowStockIds);
        System.out.println("Total Units Available: " + totalUnits);
        if (maxId != -1) {
            System.out.println("Highest Stock Product: " + productNames.get(maxId) + " (" + maxQty + ")");
        }
        displayUniqueCategories();
    }
}