public class PhysicalProduct extends Product{
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.printf("| Physical | ID: %s | Tên: %s | Giá: %.2f | Trọng lượng: %.1f kg |\n", id, name, price, weight);
    }
}
