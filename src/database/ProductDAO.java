package database;

import model.Product;
import model.FoodProduct;
import model.Clothing;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.util.List;
import java.util.ArrayList;
import exception.InvalidInputException;

public class ProductDAO {


    private Product extractProductfromResultSet(ResultSet resultSet) throws SQLException, InvalidInputException {
        int id = resultSet.getInt("product_id");
        String type = resultSet.getString("type");
        String name = resultSet.getString("name");
        double price = resultSet.getDouble("price");
        boolean stock = resultSet.getBoolean("is_in_stock");

        if (type == null || type.trim().isEmpty()) {
            throw new InvalidInputException("Product type is invalid (null or empty)");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Product name is invalid (null or empty)");
        }
        if (price < 0) {
            throw new InvalidInputException("Product price cannot be negative");
        }

        if ("Food".equalsIgnoreCase(type)) {
            return new FoodProduct(id, type, name, price, stock);
        } else if ("Clothing".equalsIgnoreCase(type)) {
            return new Clothing(id, type, name, price, stock);
        } else {
            return new Product(id, type, name, price, stock) {
                @Override
                public void displayCategory() {
                    System.out.println(name + " is an unknown product type");
                }
            };
        }
    }

    public Product getProductById(int productID){
        String sql = "SELECT * FROM product WHERE product_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, productID);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                return extractProductfromResultSet(resultSet);
            }
        } catch (SQLException | InvalidInputException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return null;
    }
    public void insertProducts(Product productV) {
        String sql = "INSERT INTO product (type, name, price, is_in_stock) VALUES (?, ?, ?, ?)";

        Connection connection = DatabaseConnection.getConnection();

        try {
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, productV.getType());
            statement.setString(2, productV.getName());
            statement.setDouble(3, productV.getPrice());
            statement.setBoolean(4, productV.getStock());
            int rowInserted = statement.executeUpdate();

            if (rowInserted > 0) {
                System.out.println("Products inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Product insertion failed");
            e.printStackTrace();

        } finally {
            DatabaseConnection.closeConnection(connection);
        }
    }

    public void getAllProducts() {
        String sql = "SELECT * FROM product";

        Connection connection = DatabaseConnection.getConnection();

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            System.out.println("\n --- ALL PRODUCTS --- ");

            while (resultSet.next()) {
                int id = resultSet.getInt("product_id");
                String type = resultSet.getString("type");
                String name = resultSet.getString("name");
                double price = resultSet.getDouble("price");
                boolean stock = resultSet.getBoolean("is_in_stock");

                System.out.println("Type: " + type);
                System.out.println("Name: " + name);
                System.out.println("Price: " + price);
                System.out.println("Is available: " + stock);
                System.out.println("---");

            }
        } catch (SQLException e) {
            System.out.println("Selection Failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }

    }

    public boolean updateProducts(Product product) {
        String sql = "UPDATE product SET type = ?, name = ?, price = ?, is_in_stock = ?" + " WHERE product_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, product.getType());
            statement.setString(2, product.getName());
            statement.setDouble(3, product.getPrice());
            statement.setBoolean(4, product.getStock());
            statement.setInt(5, product.getId());

            int rowsUpdated = statement.executeUpdate();
            statement.close();

            if (rowsUpdated > 0) {
                System.out.println(" Products updated: " + product.getName());
                return true;

            }

        } catch (SQLException e) {
            System.out.println("Update Failed");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }

    public boolean DeleteProducts(Product product){
        String sql = "DELETE FROM product WHERE product_id = ?";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null ) return false;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, product.getId());

            int rowsDeleted = statement.executeUpdate();
            statement.close();

            if (rowsDeleted > 0){
                System.out.println("Product deleted");
                return true;

            } else {
                System.out.println("No product found with ID");
            }
        } catch(SQLException e){
            e.printStackTrace();
            System.out.println("Deletion failed");
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return false;
    }


    //SEARCH BY NAME
    public List<Product> searchByName(String name){
        List<Product> productList = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE name ILIKE ? ORDER BY name";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return productList;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1,"%" + name + "%");

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                Product product = extractProductfromResultSet(resultSet);
                if (product != null){
                    productList.add(product);
                }
            }

            resultSet.close();
            statement.close();
            System.out.println("Found " + productList.size() + " products");
        } catch (SQLException | InvalidInputException e) {
            System.out.println("Search failed!");
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return productList;
    }



    //SEARCH BY PRICE
    public List<Product> searchByPrice(Double minPrice, double maxPrice){
        List<Product> productList = new ArrayList<>();

        String sql = "SELECT * FROM product WHERE price BETWEEN ? AND ? ORDER BY price DESC";

        Connection connection = DatabaseConnection.getConnection();
        if (connection == null) return productList;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1, minPrice);
            statement.setDouble(2, maxPrice);

            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                Product product = extractProductfromResultSet(resultSet);
                if (product != null){
                    productList.add(product);
                }
            }
            resultSet.close();
            connection.close();
        } catch (SQLException | InvalidInputException e) {
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection(connection);
        }
        return productList;
    }

    public List<Product> searchByMinPrice(double minPrice){

        List<Product> productList = new ArrayList<>();

        String sql = "SELECT * FROM product WHERE price >= ? ORDER BY price DESC";

        Connection connection = DatabaseConnection.getConnection();

        if (connection == null) return productList;

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
               Product product = extractProductfromResultSet(resultSet);
               if (product != null){
                   productList.add(product);
               }
            }
            resultSet.close();
            connection.close();
        } catch (SQLException e){
            e.printStackTrace();
        } catch (InvalidInputException e){
            e.printStackTrace();
        }
        finally {
            DatabaseConnection.closeConnection(connection);
        }

        return productList;


    }
}

