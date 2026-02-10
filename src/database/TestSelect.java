package database;
import exception.InvalidInputException;
import model.Product;
import model.FoodProduct;

public class TestSelect {
    public static void main(String[] ags){
        ProductDAO dao = new ProductDAO();

        dao.getAllProducts();

    }
}