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
public class QuanLyDichVu {
    private ArrayList<DichVu> danhSachDichVu = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void hienThiMenu() {
        int chon;
        do {
            System.out.println("\n===== QUAN LY DICH VU =====");
            System.out.println("1. Them dich vu");
            System.out.println("2. Hien thi danh sach dich vu");
            System.out.println("3. Xoa dich vu");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> themDichVu();
                case 2 -> hienThiDanhSach();
                case 3 -> xoaDichVu();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void themDichVu() {
        System.out.print("Nhap ten dich vu: ");
        String ten = sc.nextLine();
        System.out.print("Nhap gia: ");
        double gia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap don vi tinh: ");
        String donVi = sc.nextLine();

        danhSachDichVu.add(new DichVu(ten, gia, donVi));
        System.out.println("Them dich vu thanh cong!");
    }

    private void hienThiDanhSach() {
        if (danhSachDichVu.isEmpty()) {
            System.out.println("Chua co dich vu nao!");
            return;
        }
        System.out.println("Danh sach dich vu:");
        for (DichVu dv : danhSachDichVu) {
            System.out.println(dv);
        }
    }

    private void xoaDichVu() {
        System.out.print("Nhap ten dich vu can xoa: ");
        String ten = sc.nextLine();
        boolean removed = danhSachDichVu.removeIf(dv -> dv.getTen().equalsIgnoreCase(ten));
        if (removed) {
            System.out.println("Xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay dich vu!");
        }
    }

    public ArrayList<DichVu> getDanhSachDichVu() {
        return danhSachDichVu;
    }
}
