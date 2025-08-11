/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GiatUi;

/**
 *
 * @author Tai Smart PC
 */
import java.util.ArrayList;
import java.util.Scanner;
public class QuanLyKhachHang {
     private ArrayList<KhachHang> dsKhach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int chon;
        do {
            System.out.println("\n--- Quản lý khách hàng ---");
            System.out.println("1. Thêm khách hàng");
            System.out.println("2. Sửa khách hàng");
            System.out.println("3. Xóa khách hàng");
            System.out.println("4. Xem danh sách khách hàng");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1: themKhachHang(); break;
                case 2: suaKhachHang(); break;
                case 3: xoaKhachHang(); break;
                case 4: hienThi(); break;
                case 0: break;
                default: System.out.println("Chọn sai!");
            }
        } while (chon != 0);
    }

    private void themKhachHang() {
        System.out.print("Nhập tên: ");
        String ten = sc.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String sdt = sc.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc.nextLine();
        dsKhach.add(new KhachHang(ten, sdt, diaChi));
        System.out.println("Đã thêm khách hàng.");
    }

    private void suaKhachHang() {
        System.out.print("Nhập số điện thoại khách muốn sửa: ");
        String sdt = sc.nextLine();
        for (KhachHang kh : dsKhach) {
            if (kh.getSdt().equals(sdt)) {
                System.out.print("Nhập tên mới: ");
                kh.setTen(sc.nextLine());
                System.out.print("Nhập địa chỉ mới: ");
                kh.setDiaChi(sc.nextLine());
                System.out.println("Đã cập nhật.");
                return;
            }
        }
        System.out.println("Không tìm thấy khách hàng.");
    }

    private void xoaKhachHang() {
        System.out.print("Nhập số điện thoại khách muốn xóa: ");
        String sdt = sc.nextLine();
        dsKhach.removeIf(kh -> kh.getSdt().equals(sdt));
        System.out.println("Đã xóa nếu tồn tại.");
    }

    private void hienThi() {
        for (KhachHang kh : dsKhach) {
            System.out.println(kh);
        }
    }
}
