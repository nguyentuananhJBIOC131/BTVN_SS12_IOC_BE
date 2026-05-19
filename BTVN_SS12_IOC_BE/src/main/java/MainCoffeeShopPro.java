import java.util.ArrayList;
import java.util.Scanner;

interface IPromotion {
    void applyDiscount(double percentage);
}

abstract class BaseDrink {
    private String id;
    private String name;
    private double price;

    public BaseDrink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public abstract void prepare();

    public void displayDrink() {
        System.out.printf("[ID: %s] %s | Giá: %,.0f VNĐ\n", id, name, price);
    }
}

class CoffeeDrink extends BaseDrink implements IPromotion {
    public CoffeeDrink(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("   -> Cách pha chế: Pha bằng máy.");
    }

    @Override
    public void applyDiscount(double percentage) {
        // Lấy giá cũ qua getter, tính toán và set lại giá mới qua setter
        double newPrice = getPrice() - (getPrice() * percentage / 100);
        setPrice(newPrice);
    }
}

class FruitTeaDrink extends BaseDrink implements IPromotion {
    public FruitTeaDrink(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("   -> Cách pha chế: Lắc với đá và trái cây tươi.");
    }

    @Override
    public void applyDiscount(double percentage) {
        double newPrice = getPrice() - (getPrice() * percentage / 100);
        setPrice(newPrice);
    }
}

public class MainCoffeeShopPro {
    static ArrayList<BaseDrink> menu = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ ĐỒ UỐNG COFFEESHOP PRO ===");
            System.out.println("1. Thêm món vào Menu");
            System.out.println("2. Hiển thị Menu");
            System.out.println("3. Áp dụng mã giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê (Giá trung bình)");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng (1-6): ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: addDrink(); break;
                case 2: showMenu(); break;
                case 3: applyPromo(); break;
                case 4: deleteDrink(); break;
                case 5: showStatistics(); break;
                case 6:
                    System.out.println("Đã thoát phần mềm. Tạm biệt!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }


    private static void addDrink() {
        try {
            System.out.print("Nhập ID thức uống: ");
            String id = sc.nextLine();
            System.out.print("Nhập Tên thức uống: ");
            String name = sc.nextLine();
            System.out.print("Nhập Giá bán (VNĐ): ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Chọn loại (1-Cà phê, 2-Trà trái cây): ");
            int type = Integer.parseInt(sc.nextLine());

            if (type == 1) {
                menu.add(new CoffeeDrink(id, name, price));
                System.out.println("Đã thêm Cà phê thành công!");
            } else if (type == 2) {
                menu.add(new FruitTeaDrink(id, name, price));
                System.out.println("Đã thêm Trà trái cây thành công!");
            } else {
                System.out.println("Loại không hợp lệ, thao tác bị hủy.");
            }
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu! Vui lòng nhập đúng định dạng số cho Giá bán/Loại.");
        }
    }

    private static void showMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện đang trống.");
            return;
        }
        System.out.println("\n--- MENU ĐỒ UỐNG ---");
        for (BaseDrink drink : menu) {
            drink.displayDrink();
            drink.prepare();
        }
    }

    private static void applyPromo() {
        if (menu.isEmpty()) {
            System.out.println("Menu trống, không thể áp dụng giảm giá.");
            return;
        }
        try {
            System.out.print("Nhập phần trăm giảm giá (%): ");
            double percent = Double.parseDouble(sc.nextLine());

            for (BaseDrink drink : menu) {
                if (drink instanceof IPromotion) {
                    ((IPromotion) drink).applyDiscount(percent);
                }
            }
            System.out.println("Đã áp dụng giảm giá " + percent + "% cho toàn bộ menu!");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu!");
        }
    }

    private static void deleteDrink() {
        System.out.print("Nhập ID món cần xóa: ");
        String id = sc.nextLine();

        for (int i = 0; i < menu.size(); i++) {
            if (menu.get(i).getId().equalsIgnoreCase(id)) {
                menu.remove(i);
                System.out.println("Đã xóa món thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy đồ uống có ID: " + id);
    }

    private static void showStatistics() {
        if (menu.isEmpty()) {
            System.out.println("Menu trống, không có dữ liệu để thống kê.");
            return;
        }
        double total = 0;
        for (BaseDrink drink : menu) {
            total += drink.getPrice();
        }
        double average = total / menu.size();
        System.out.printf("=> Giá trung bình của tất cả đồ uống trong Menu: %,.0f VNĐ\n", average);
    }
}