package Source;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
    private int soNguoi;
    private int soNha;
    private Nguoi[] list;

    public HoDan() {
        list = new Nguoi[10];
    }

    public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi, int soNha) {
        super(hoTen, ngaySinh, ngheNghiep);
        this.soNguoi = soNguoi;
        this.soNha = soNha;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap so nguoi trong ho dan: ");
        this.soNguoi = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap so nha: ");
        this.soNha = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < soNguoi; i++) {
            System.out.println("Nhap thong tin nguoi thu " + (i + 1) + ":");
            list[i] = new Nguoi();
            list[i].nhapThongTin(sc);
        }
    }

    public void hienThiThongTin() {
        System.out.println("So nha: " + soNha);
        System.out.println("So nguoi trong ho dan: " + soNguoi);
        for (int i = 0; i < soNguoi; i++) {
            System.out.println("Thong tin nguoi thu " + (i + 1) + ":");
            list[i].hienThiThongTin();
        }
    }

    public Nguoi[] getList() {
        return list;
    }

    public int getSoNguoi() {
        return soNguoi;
    }
}
