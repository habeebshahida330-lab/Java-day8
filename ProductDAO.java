
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {

    // 1. Add Product
    public void addProduct(int id, String name,
                           String category, double price,
                           int quantity) throws SQLException {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product added successfully.");
            }
        }
    }

    // 2. View Products
    public void viewProducts() throws SQLException {

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Product ID: "
                        + rs.getInt("product_id"));
                System.out.println("Product Name: "
                        + rs.getString("product_name"));
                System.out.println("Category: "
                        + rs.getString("category"));
                System.out.println("Price: "
                        + rs.getDouble("price"));
                System.out.println("Stock Quantity: "
                        + rs.getInt("stock_quantity"));
                System.out.println("--------------------");
            }
        }
    }

    // 3. Update Product Price
    public void updateProduct(int id, double price)
            throws SQLException {

        String sql =
                "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product price updated successfully.");
            } else {
                System.out.println("Product not found.");
            }
        }
    }

    // 4. Delete Product
    public void deleteProduct(int id) throws SQLException {

        String sql =
                "DELETE FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Product not found.");
            }
        }
    }
}
