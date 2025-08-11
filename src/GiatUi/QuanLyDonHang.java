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
public class QuanLyDonHang {
     private ArrayList<DonHang> danhSachDonHang = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void hienThiMenu() {
        int chon;
        do {
            System.out.println("\n===== QUAN LY DON HANG =====");
            System.out.println("1. Tao don hang");
            System.out.println("2. Hien thi don hang");
            System.out.println("3. Cap nhat trang thai don hang");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> taoDonHang();
                case 2 -> hienThiDanhSach();
                case 3 -> capNhatTrangThai();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void taoDonHang() {
        System.out.print("Nhap ma don: ");
        String maDon = sc.nextLine();
        System.out.print("Nhap ten khach hang: ");
        String tenKH = sc.nextLine();
        System.out.print("Nhap dich vu: ");
        String dichVu = sc.nextLine();
        System.out.print("Nhap so luong: ");
        int soLuong = Integer.parseInt(sc.nextLine());

        DonHang dh = new DonHang(maDon, tenKH, dichVu, soLuong, "Dang giat");
        danhSachDonHang.add(dh);
        System.out.println("Tao don hang thanh cong!");
    }

    private void hienThiDanhSach() {
        if (danhSachDonHang.isEmpty()) {
            System.out.println("Chua co don hang nao!");
            return;
        }
        System.out.println("Danh sach don hang:");
        for (DonHang dh : danhSachDonHang) {
            System.out.println(dh);
        }
    }

    private void capNhatTrangThai() {
        System.out.print("Nhap ma don hang can cap nhat: ");
        String maDon = sc.nextLine();
        for (DonHang dh : danhSachDonHang) {
            if (dh.getMaDon().equalsIgnoreCase(maDon)) {
                System.out.print("Nhap trang thai moi: ");
                String trangThai = sc.nextLine();
                dh.setTrangThai(trangThai);
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay don hang!");
    }
}
