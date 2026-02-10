package database;
import exception.InvalidInputException;
import model.FoodProduct;
import model.Product;

public class TestInsert {
    public static void main(String[] ags) throws InvalidInputException {
        Product p1 = new FoodProduct("Food", "Pear", 70, true, "22-12-2026", 50);

        ProductDAO dao = new ProductDAO();
        dao.insertProducts(p1);

    }

}
