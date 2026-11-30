
import java.sql.SQLException;
import java.util.Scanner;

public class ProductManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        int choice;

        do {
            System.out.println("\n--- Product Inventory System ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product Price");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Stock Quantity: ");
                        int quantity = sc.nextInt();

                        dao.addProduct(
                                id, name, category, price, quantity);
                        break;

                    case 2:
                        dao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter Product ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        dao.updateProduct(updateId, newPrice);
                        break;

                    case 4:
                        System.out.print("Enter Product ID: ");
                        int deleteId = sc.nextInt();

                        dao.deleteProduct(deleteId);
                        break;

                    case 5:
                        System.out.println("Exiting application.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: "
                        + e.getMessage());
            }

        } while (choice != 5);

        sc.close();
    }
}
