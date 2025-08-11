/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GiatUi;

/**
 *
 * @author Tai Smart PC
 */
public class DichVu {
     private String tenDichVu;
    private double giaTien;
    private String donViTinh;

    public DichVu(String tenDichVu, double giaTien, String donViTinh) {
        this.tenDichVu = tenDichVu;
        this.giaTien = giaTien;
        this.donViTinh = donViTinh;
    }

    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String tenDichVu) {
        this.tenDichVu = tenDichVu;
    }

    public double getGiaTien() {
        return giaTien;
    }

    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    @Override
    public String toString() {
        return tenDichVu + " - " + giaTien + " VNĐ/" + donViTinh;
    }
}
