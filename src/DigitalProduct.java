public class DigitalProduct extends Product{
    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void displayInfo(){
        System.out.printf("| Digital | ID: %s | Tên: %s | Giá: %.2f | Dung lượng: %.1f MB |\n", id, name, price, size);
    }
}
