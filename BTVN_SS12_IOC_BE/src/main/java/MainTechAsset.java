import java.util.ArrayList;
import java.util.Scanner;

abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public String getAssetCode() { return assetCode; }
    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }

    public abstract double getMarketValue();

    public void displayInfo() {
        System.out.printf("[Mã: %s] Tên: %s | Giá gốc: %,.0f VNĐ\n", assetCode, name, purchasePrice);
    }
}

class Computer extends Asset {
    private String ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, String ram, String cpu) {
        super(assetCode, name, purchasePrice); // Dùng super() để gọi constructor lớp cha
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return this.purchasePrice * 0.80;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   -> Loại: Máy tính | CPU: " + cpu + " | RAM: " + ram);
    }
}

class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice); // Dùng super() để gọi constructor lớp cha
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue() {
        return this.purchasePrice * 0.90;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("   -> Loại: Thiết bị mạng | Số cổng: " + numberOfPorts);
    }
}

public class MainTechAsset {
    static ArrayList<Asset> assetList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ TÀI SẢN TECHASSET ===");
            System.out.println("1. Nhập tài sản mới");
            System.out.println("2. Xuất báo cáo (Danh sách & Giá trị sau khấu hao)");
            System.out.println("3. Tìm kiếm tài sản");
            System.out.println("4. Sửa giá mua tài sản");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: inputAsset(); break;
                case 2: reportAssets(); break;
                case 3: handleSearchMenu(); break;
                case 4: updatePrice(); break;
                case 5:
                    System.out.println("Đã thoát chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void showValue(Asset a) {
        a.displayInfo();
        System.out.printf("   => Giá trị hiện tại (sau khấu hao): %,.0f VNĐ\n", a.getMarketValue());
    }


    private static void inputAsset() {
        try {
            System.out.print("Nhập Mã tài sản: ");
            String code = sc.nextLine();
            System.out.print("Nhập Tên tài sản: ");
            String name = sc.nextLine();
            System.out.print("Nhập Giá gốc (VNĐ): ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Loại tài sản (1-Máy tính, 2-Thiết bị mạng): ");
            int type = Integer.parseInt(sc.nextLine());

            if (type == 1) {
                System.out.print("Nhập CPU: ");
                String cpu = sc.nextLine();
                System.out.print("Nhập RAM: ");
                String ram = sc.nextLine();
                assetList.add(new Computer(code, name, price, ram, cpu));
                System.out.println("Thêm Máy tính thành công!");
            } else if (type == 2) {
                System.out.print("Nhập số cổng (Ports): ");
                int ports = Integer.parseInt(sc.nextLine());
                assetList.add(new NetworkDevice(code, name, price, ports));
                System.out.println("Thêm Thiết bị mạng thành công!");
            } else {
                System.out.println("Loại tài sản không hợp lệ.");
            }
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu! Vui lòng kiểm tra lại định dạng số.");
        }
    }

    private static void reportAssets() {
        if (assetList.isEmpty()) {
            System.out.println("Danh sách tài sản đang trống.");
            return;
        }
        System.out.println("\n--- BÁO CÁO TÀI SẢN ---");
        for (Asset a : assetList) {
            showValue(a);
        }
    }

    private static void handleSearchMenu() {
        System.out.println("Bạn muốn tìm kiếm theo tiêu chí nào?");
        System.out.println("1. Tìm theo Mã tài sản");
        System.out.println("2. Tìm các tài sản có giá trị lớn hơn mức chỉ định");
        System.out.print("Chọn (1-2): ");
        try {
            int option = Integer.parseInt(sc.nextLine());
            if (option == 1) {
                System.out.print("Nhập mã tài sản cần tìm: ");
                String code = sc.nextLine();
                searchAsset(code);
            } else if (option == 2) {
                System.out.print("Nhập mức giá tối thiểu (VNĐ): ");
                double minPrice = Double.parseDouble(sc.nextLine());
                searchAsset(minPrice);
            } else {
                System.out.println("Lựa chọn không hợp lệ.");
            }
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu!");
        }
    }

    public static void searchAsset(String code) {
        boolean found = false;
        System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
        for (Asset a : assetList) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                showValue(a);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Không tìm thấy tài sản có mã: " + code);
    }

    public static void searchAsset(double minPrice) {
        boolean found = false;
        System.out.println("\n--- KẾT QUẢ TÌM KIẾM (Giá > " + minPrice + ") ---");
        for (Asset a : assetList) {
            if (a.getPurchasePrice() > minPrice) {
                showValue(a);
                found = true;
            }
        }
        if (!found) System.out.println("Không có tài sản nào vượt mức giá này.");
    }

    private static void updatePrice() {
        System.out.print("Nhập Mã tài sản cần cập nhật giá: ");
        String code = sc.nextLine();

        for (Asset a : assetList) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                try {
                    System.out.print("Giá hiện tại là " + a.getPurchasePrice() + ". Nhập giá mới: ");
                    double newPrice = Double.parseDouble(sc.nextLine());
                    a.setPurchasePrice(newPrice);
                    System.out.println("Cập nhật giá thành công!");
                } catch (Exception e) {
                    System.out.println("Lỗi nhập liệu! Hủy cập nhật.");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy tài sản với mã: " + code);
    }
}