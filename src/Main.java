import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductDatabase database = ProductDatabase.getInstance();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nQUẢN LÝ SẢN PHẨM");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Loại (1. Physical, 2. Digital): ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Giá: ");
                    double price = Double.parseDouble(sc.nextLine());
                    System.out.print(type == 1 ? "Trọng lượng (kg): " : "Dung lượng (MB): ");
                    double value = Double.parseDouble(sc.nextLine());

                    Product p = ProductFactory.createProduct(type, id, name, price, value);
                    if (p != null) {
                        database.addProduct(p);
                    }
                    break;

                case 2:
                    database.getAll().forEach(Product::displayInfo);
                    break;

                case 3:
                    System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                    String updateId = sc.nextLine();

                    if (database.findById(updateId) == null) {
                        System.out.println("ID không tồn tại");
                        break;
                    }

                    System.out.println("Nhập thông tin mới");
                    System.out.print("Loại (1. Vật lý, 2. Digital): ");
                    int updateType = Integer.parseInt(sc.nextLine());
                    System.out.print("Tên mới: ");
                    String updateName = sc.nextLine();
                    System.out.print("Giá mới: ");
                    double updatePrice = Double.parseDouble(sc.nextLine());
                    System.out.print(updateType == 1 ? "Trọng lượng mới (kg): " : "Dung lượng mới (MB): ");
                    double updateValue = Double.parseDouble(sc.nextLine());

                    Product newProduct = ProductFactory.createProduct(updateType, updateId, updateName, updatePrice, updateValue);
                    database.updateProduct(updateId, newProduct);
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    database.removeProduct(sc.nextLine());
                    System.out.println("Đã xóa xong");
                    break;

                case 5:
                    System.out.println("Đang thoát hệ thống");
                    return;

                default:
                    System.out.println("Vui lòng nhập lại chức năng");
            }
        }
    }
}