package Source;

import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class Nguoi {
    private String hoTen;
    private Date ngaySinh;
    private String ngheNghiep;

    public Nguoi(){

    }

    public Nguoi(String hoTen, Date ngaySinh, String ngheNghiep) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.ngheNghiep = ngheNghiep;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/MM/yyyy): ");
        String strDate = sc.nextLine();
        this.ngaySinh = strToDate(strDate);
        System.out.print("Nhap nghe nghiep: ");
        this.ngheNghiep = sc.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + dateToString(ngaySinh));
        System.out.println("Nghe nghiep: " + ngheNghiep);
    }

    private Date strToDate(String strDate) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
            return formatter.parse(strDate);
        } catch (Exception e) {
            System.out.println("Loi dinh dang ngay thang!");
            return null;
        }
    }

    private String dateToString(Date date) {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        return formatter.format(date);
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

}
