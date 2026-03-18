public class ProductFactory {
    public static Product createProduct(int type, String id, String name, double price, double value) {
        if (type == 1) {
            return new PhysicalProduct(id, name, price, value);
        } else if (type == 2) {
            return new DigitalProduct(id, name, price, value);
        }
        return null;
    }
}
