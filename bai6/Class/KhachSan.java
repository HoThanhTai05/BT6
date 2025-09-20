package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	// thuoc tinh
	private ArrayList<KhachTro> ds140;

	// phuong thuc
	// ham khoi tao
	public KhachSan() {
		ds140 = new ArrayList<KhachTro>(10);
	}

	// ham them khach tro vao khach san
	public void themKhachTro(KhachTro kt140) {
		ds140.add(kt140);
	}

	// ham nhap danh sach
	public void nhapDanhSach(Scanner sc140) {
		KhachTro khach140;

		System.out.print("Nhap vao so luong khach: ");
		int n140 = sc140.nextInt();
		sc140.nextLine();

		System.out.println("Nhap vao thong tin khach tro:");
		for (int i140 = 0; i140 < n140; i140++) {
			System.out.println("Khach tro thu " + (i140 + 1) + " la:");
			khach140 = new KhachTro();
			khach140.nhapThongTin(sc140);
			themKhachTro(khach140);
		}
	}

	// ham hien thi
	public void hienThiDanhSach() {
		for (KhachTro khach140 : ds140) {
			khach140.hienThiThongTin();
		}
	}

	// ham tinh tien
	public double tinhTien(int CMND140) {
		double tien140 = 0;

		for (KhachTro khach140 : ds140) {
			if (khach140.getCMND() == CMND140) {
				tien140 = khach140.getSoNgayTro140() * khach140.getGiaPhong140();
			}
		}

		return tien140;
	}
}