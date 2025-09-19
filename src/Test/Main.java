package Test;
import java.util.Scanner;
import Class.PhanSo;
public class Main {
    public static void main(String[] args108) {
        Scanner sc108=new Scanner(System.in);
        PhanSo ps1_108=new PhanSo();
        PhanSo ps2_108=new PhanSo();
        PhanSo psTong108 =new PhanSo();

        System.out.println("Nhap vao phan so thu nhat:");
        ps1_108.nhapPS(sc108);
        System.out.println("Nhap vao phan so thu hai:");
        ps2_108.nhapPS(sc108);

        psTong108=ps1_108.congPS(ps2_108);

        System.out.println("\nPhan so thu nhat la:");
        ps1_108.hienThiPS();
        System.out.println("\nPhan so thu hai la:");
        ps2_108.hienThiPS();
        System.out.println("\nPhan so tong la:");
        psTong108.hienThiPS();

        sc108.close();
    }
}