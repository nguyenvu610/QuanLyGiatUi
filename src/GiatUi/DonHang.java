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
import java.util.Date;
import java.util.List;

public class DonHang {
    private String maDonHang;
    private KhachHang khachHang;
    private Date ngayNhan;
    private Date ngayTra;
    private List<DichVu> danhSachDichVu;
    private String trangThai;
    private boolean daThanhToan;

    public DonHang(String maDonHang, KhachHang khachHang, Date ngayNhan, Date ngayTra) {
        this.maDonHang = maDonHang;
        this.khachHang = khachHang;
        this.ngayNhan = ngayNhan;
        this.ngayTra = ngayTra;
        this.danhSachDichVu = new ArrayList<>();
        this.trangThai = "Đang giặt";
        this.daThanhToan = false;
    }

    public void themDichVu(DichVu dv) {
        danhSachDichVu.add(dv);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (DichVu dv : danhSachDichVu) {
            tong += dv.getGiaTien();
        }
        return tong;
    }

    public void capNhatTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public void thanhToan() {
        this.daThanhToan = true;
        this.trangThai = "Đã thanh toán";
    }

    @Override
    public String toString() {
        return "Mã đơn: " + maDonHang + ", Khách hàng: " + khachHang.getHoTen()
                + ", Trạng thái: " + trangThai
                + ", Tổng tiền: " + tinhTongTien() + " VNĐ";
    }
}
