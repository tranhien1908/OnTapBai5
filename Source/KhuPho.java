package Source;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;
import java.util.Calendar;

public class KhuPho {
    private ArrayList<HoDan> dshd;

    public KhuPho() {
        dshd = new ArrayList<>();
    }

    public void themHoDan(HoDan hd) {
        dshd.add(hd);
    }

    public void nhapDanhSach(Scanner sc){
        HoDan hoDan;

        System.out.print("Nhap so ho dan trong khu pho: ");
        int soHoDan = sc.nextInt();
        sc.nextLine();

        System.out.println("---Nhap thong tin chi tiet tung ho dan---");
        for(int i=0; i<soHoDan; i++){
            System.out.println("Nhap thong tin ho dan thu " + (i+1) + ":");
            hoDan = new HoDan();
            hoDan.nhapThongTin(sc);
            themHoDan(hoDan);
        }
    }

    public void hienThiThongTin(){
        System.out.println("===Thong tin chi tiet tung ho dan trong khu pho===");
        for(int i=0; i<dshd.size(); i++){
            System.out.println("Thong tin ho dan thu " + (i+1) + ":");
            dshd.get(i).hienThiThongTin();
        }
    }

    public void timKiemThongTin(){
        Calendar cal = Calendar.getInstance();
        int namHienTai = cal.get(Calendar.YEAR);

        for(int i=0; i<dshd.size(); i++){
            Nguoi[] dstv = dshd.get(i).getList();
            for(int j=0; j<dshd.get(i).getSoNguoi(); j++){
                Date ngaySinh = dstv[j].getNgaySinh();

                // Kiểm tra null để tránh lỗi
                if(ngaySinh != null){
                    cal.setTime(ngaySinh);
                    int namSinh = cal.get(Calendar.YEAR);
                    int tuoi = namHienTai - namSinh;

                    if(tuoi >= 80){
                        System.out.println("Thong tin nguoi 80 tuoi trong ho dan so " + (i+1) + ":");
                        dstv[j].hienThiThongTin();
                    }
                }
            }
        }
    }
}
