package presentation;

import business.MovieBusiness;
import model.dto.MovieDTO;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static Scanner sc = new Scanner(System.in);
    private static MovieBusiness business = new MovieBusiness();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ PHIM ===");
            System.out.println("1. Thêm phim");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật thông tin");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": add(); break;
                case "2": display(); break;
                case "3": update(); break;
                case "4": delete(); break;
                case "0": System.out.println("Kết thúc chương trình."); return;
                default: System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
            }
        }
    }

    // Các hàm tiện ích bắt lỗi nhập liệu
    private static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Lỗi: Không được để trống dữ liệu!");
        }
    }

    private static int inputInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Định dạng không hợp lệ, vui lòng nhập số nguyên!");
            }
        }
    }

    private static void add() {
        System.out.println("\n--- THÊM PHIM MỚI ---");
        String title = inputString("Nhập tiêu đề: ");
        String director = inputString("Nhập đạo diễn: ");
        int year = inputInt("Nhập năm phát hành: ");

        business.addMovie(new MovieDTO(0, title, director, year));
        System.out.println("-> Thêm dữ liệu thành công!");
    }

    private static void display() {
        List<MovieDTO> list = business.getAllMovies();
        System.out.println("\n--- DANH SÁCH PHIM ---");
        if (list.isEmpty()) {
            System.out.println("Chưa có dữ liệu phim.");
            return;
        }
        for (MovieDTO dto : list) {
            System.out.println(dto.toString());
        }
    }

    private static void update() {
        System.out.println("\n--- SỬA THÔNG TIN PHIM ---");
        int id = inputInt("Nhập ID phim cần sửa: ");
        String title = inputString("Nhập tiêu đề mới: ");
        String director = inputString("Nhập đạo diễn mới: ");
        int year = inputInt("Nhập năm phát hành mới: ");

        business.updateMovie(new MovieDTO(id, title, director, year));
        System.out.println("-> Đã gửi lệnh cập nhật!");
    }

    private static void delete() {
        System.out.println("\n--- XÓA PHIM ---");
        int id = inputInt("Nhập ID phim cần xóa: ");
        business.deleteMovie(id);
        System.out.println("-> Đã gửi lệnh xóa!");
    }
}
