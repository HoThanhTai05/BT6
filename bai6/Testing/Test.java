package Testing;

import java.util.Scanner;

import Class.KhachSan;

public class Test {

	public static void main(String[] args) {
		Scanner sc140 = new Scanner(System.in);

		KhachSan ql140 = new KhachSan();

		ql140.nhapDanhSach(sc140);

		System.out.print("Nhap vao khach tro can tinh tien: ");
		int cmnd140 = sc140.nextInt();

		System.out.println("==> Tong tien la: " + ql140.tinhTien(cmnd140));

		sc140.close();
	}

}