/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GiatUi;

/**
 *
 * @author Tai Smart PC
 */
import java.util.Scanner;
public class QuanLyTiemGiatUi {
    private Scanner sc = new Scanner(System.in);

    private QuanLyKhachHang qlKhachHang = new QuanLyKhachHang();
    private QuanLyDichVu qlDichVu = new QuanLyDichVu();
    private QuanLyDonHang qlDonHang = new QuanLyDonHang();

    public void chay() {
        int chon;
        do {
            System.out.println("\n===== MENU CHÍNH =====");
            System.out.println("1. Quản lý khách hàng");
            System.out.println("2. Quản lý dịch vụ");
            System.out.println("3. Tạo và quản lý đơn hàng");
            System.out.println("4. Thanh toán");
            System.out.println("5. Tra cứu đơn hàng");
            System.out.println("6. Thống kê - báo cáo");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: qlKhachHang.menu(); break;
                case 2: qlDichVu.menu(); break;
                case 3: qlDonHang.menu(); break;
                case 4: qlDonHang.thanhToan(); break;
                case 5: qlDonHang.traCuu(); break;
                case 6: qlDonHang.thongKe(); break;
                case 0: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Chọn sai!"); break;
            }
        } while (chon != 0);
    }
}
