package Testing;

import java.util.Scanner;
import Source.KhuPho;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        KhuPho qlkp = new KhuPho();

        qlkp.nhapDanhSach(sc);

        System.out.println("\n\n-----------------------------------");
        System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
        qlkp.timKiemThongTin();
    }

    //Mã Sv: 23115053122312
}
