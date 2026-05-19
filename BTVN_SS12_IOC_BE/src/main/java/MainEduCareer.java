import java.util.ArrayList;
import java.util.Scanner;

interface ICapability {
    void checkPerformance();
}

abstract class Staff implements ICapability {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public abstract double calculateTotalSalary();

    public void displayInfo() {
        System.out.printf("\n[ID: %s] Tên: %s | Lương CB: %,.0f VNĐ\n", id, name, baseSalary);
    }
}

class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public void setTeachingHours(int teachingHours) { this.teachingHours = teachingHours; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000.0); // 200k/giờ
    }

    @Override
    public void checkPerformance() {
        if (teachingHours >= 40) {
            System.out.println("-> Đánh giá: Giảng viên Xuất sắc (vượt định mức giờ dạy).");
        } else {
            System.out.println("-> Đánh giá: Giảng viên Đạt yêu cầu.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Vị trí: Giảng viên | Số giờ dạy: " + teachingHours + " giờ");
    }
}

class AdminStaff extends Staff {
    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if (bonus >= 1000000) {
            System.out.println("-> Đánh giá: Nhân viên Xuất sắc (nhận thưởng cao).");
        } else {
            System.out.println("-> Đánh giá: Hoàn thành nhiệm vụ.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Vị trí: Hành chính | Tiền thưởng: %,.0f VNĐ\n", bonus);
    }
}

public class MainEduCareer {
    static ArrayList<Staff> staffList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ NHÂN SỰ EDUCAREER ===");
            System.out.println("1. Thêm mới Nhân viên");
            System.out.println("2. Hiển thị danh sách & Tính lương");
            System.out.println("3. Cập nhật thông tin theo ID");
            System.out.println("4. Xóa nhân viên theo ID");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập một số nguyên hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    addStaff();
                    break;
                case 2:
                    displayStaff();
                    break;
                case 3:
                    updateStaff();
                    break;
                case 4:
                    deleteStaff();
                    break;
                case 5:
                    System.out.println("Đã thoát hệ thống. Tạm biệt!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại!");
            }
        }
    }

    private static void addStaff() {
        try {
            System.out.print("Nhập ID nhân viên: ");
            String id = sc.nextLine();
            System.out.print("Nhập Tên nhân viên: ");
            String name = sc.nextLine();
            System.out.print("Nhập Lương cơ bản: ");
            double baseSalary = Double.parseDouble(sc.nextLine());

            System.out.println("Chọn loại nhân viên (1 - Giảng viên | 2 - Hành chính): ");
            int type = Integer.parseInt(sc.nextLine());

            if (type == 1) {
                System.out.print("Nhập số giờ dạy: ");
                int hours = Integer.parseInt(sc.nextLine());
                staffList.add(new Lecturer(id, name, baseSalary, hours));
                System.out.println("Đã thêm Giảng viên thành công!");
            } else if (type == 2) {
                System.out.print("Nhập tiền thưởng phụ cấp: ");
                double bonus = Double.parseDouble(sc.nextLine());
                staffList.add(new AdminStaff(id, name, baseSalary, bonus));
                System.out.println("Đã thêm Nhân viên hành chính thành công!");
            } else {
                System.out.println("Loại nhân viên không hợp lệ!");
            }
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu! Vui lòng nhập đúng định dạng số cho Lương/Giờ/Thưởng.");
        }
    }

    private static void displayStaff() {
        if (staffList.isEmpty()) {
            System.out.println("Danh sách hiện đang trống!");
            return;
        }
        System.out.println("\n--- DANH SÁCH NHÂN SỰ ---");
        for (Staff s : staffList) {
            s.displayInfo();
            System.out.printf("=> TỔNG LƯƠNG THỰC NHẬN: %,.0f VNĐ\n", s.calculateTotalSalary());
            s.checkPerformance();
        }
    }

    private static void updateStaff() {
        System.out.print("Nhập ID nhân viên cần cập nhật: ");
        String searchId = sc.nextLine();

        for (Staff s : staffList) {
            if (s.getId().equals(searchId)) {
                try {
                    System.out.print("Nhập Tên mới: ");
                    s.setName(sc.nextLine());
                    System.out.print("Nhập Lương cơ bản mới: ");
                    s.setBaseSalary(Double.parseDouble(sc.nextLine()));

                    if (s instanceof Lecturer) {
                        System.out.print("Nhập số giờ dạy mới: ");
                        ((Lecturer) s).setTeachingHours(Integer.parseInt(sc.nextLine()));
                    } else if (s instanceof AdminStaff) {
                        System.out.print("Nhập tiền thưởng mới: ");
                        ((AdminStaff) s).setBonus(Double.parseDouble(sc.nextLine()));
                    }
                    System.out.println("Cập nhật thành công!");
                } catch (Exception e) {
                    System.out.println("Lỗi nhập liệu! Đã hủy cập nhật.");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên với ID: " + searchId);
    }

    private static void deleteStaff() {
        System.out.print("Nhập ID nhân viên cần xóa: ");
        String searchId = sc.nextLine();

        for (int i = 0; i < staffList.size(); i++) {
            if (staffList.get(i).getId().equals(searchId)) {
                staffList.remove(i);
                System.out.println("Đã xóa nhân viên thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên với ID: " + searchId);
    }
}