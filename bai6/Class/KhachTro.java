package Class;

import java.util.Scanner;

public class KhachTro extends Nguoi {
    // thuoc tinh
    private int soNgayTro140;
    private String loaiPhong140;
    private double giaPhong140;
    
    // phuong thuc
    // ham khoi tao khong doi so
    public KhachTro() {
    }
    
    // ham khoi tao co doi so
    public KhachTro(String hoTen, int CMND, int soNgayTro, String loaiPhong, double giaPhong) {
        this.hoTen140 = hoTen;
        this.CMND140 = CMND; 
        this.soNgayTro140 = soNgayTro;
        this.loaiPhong140 = loaiPhong;
        this.giaPhong140 = giaPhong;
    }
    
    // ham nhap
    public void nhapThongTin(Scanner sc140) {
        super.nhapThongTin(sc140);
        System.out.print("\tNhap so ngay tro: ");
        soNgayTro140 = sc140.nextInt();
        sc140.nextLine();
        System.out.print("\tNhap loai phong: ");
        loaiPhong140 = sc140.nextLine();
        System.out.print("\tNhap gia phong: ");
        giaPhong140 = sc140.nextDouble();
        sc140.nextLine();
    }
    
    // ham hien thi
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("\tSo ngay tro: " + soNgayTro140);
        System.out.println("\tLoai phong: " + loaiPhong140);
        System.out.println("\tGia phong: " + giaPhong140);
    }
    
    // ham lay ra thong tin so ngay tro
    public int getSoNgayTro140() {
        return soNgayTro140;
    }
    
    // ham lay thong tin gia phong
    public double getGiaPhong140() {
        return giaPhong140;
    }
}