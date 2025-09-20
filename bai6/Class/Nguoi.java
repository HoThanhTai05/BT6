package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen140;
	protected Date ngaySinh140;
	protected int CMND140;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen, Date ngaySinh, int CMND) {
		this.hoTen140 = hoTen;
		this.ngaySinh140 = ngaySinh;
		this.CMND140 = CMND;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc140) {
		System.out.print("\tNhap ho ten: ");
		hoTen140 = sc140.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate140 = sc140.nextLine();
		ngaySinh140 = strToDate140(strDate140);
		System.out.print("\tNhap CMND: ");
		CMND140 = sc140.nextInt();
	}

	private Date strToDate140(String strDate140) {
		Date date140 = null;
		SimpleDateFormat sdf140 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date140 = sdf140.parse(strDate140);
		} catch (ParseException e140) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date140;
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen140);
		System.out.println("\tNgay sinh: " + ngaySinh140);
		System.out.println("\tCMND: " + CMND140);
	}

	// ham lay ra thong tin CMND
	public int getCMND() {
		return CMND140;
	}
}