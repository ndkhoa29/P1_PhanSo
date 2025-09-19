package Class;
import java.util.Scanner;
public class PhanSo {
    private int tuSo108;
    private int mauSo108;

    public PhanSo() {
        tuSo108 = 0;
        mauSo108 = 1;
    }

    public PhanSo(int tuSo108, int mauSo108) {
        this.tuSo108 = tuSo108;
        this.mauSo108 = mauSo108;
    }

    public void nhapPS(Scanner sc108) {
        int a108;
        int b108;
        do {
            System.out.print("\tNhap vao tu so: ");
            a108 = sc108.nextInt();
            System.out.print("\tNhap vao mau so: ");
            b108 = sc108.nextInt();
            if (b108 == 0) {
                System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
            } else {
                tuSo108 = a108;
                mauSo108 = b108;
            }
        } while (b108 == 0);
    }

    public void hienThiPS() {
        if (tuSo108 * mauSo108 < 0) {
            System.out.println("\t-" + Math.abs(tuSo108) + "/" + Math.abs(mauSo108));
        } else {
            System.out.println("\t" + Math.abs(tuSo108) + "/" + Math.abs(mauSo108));
        }
    }

    public PhanSo congPS(PhanSo ps108) {
        int a108 = tuSo108 * ps108.mauSo108 + ps108.tuSo108 * mauSo108;
        int b108 = mauSo108 * ps108.mauSo108;
        return new PhanSo(a108, b108);
    }

    public PhanSo truPS(PhanSo ps108) {
        int a108 = tuSo108 * ps108.mauSo108 - ps108.tuSo108 * mauSo108;
        int b108 = mauSo108 * ps108.mauSo108;
        return new PhanSo(a108, b108);
    }

    public PhanSo nhanPS(PhanSo ps108) {
        int a108 = tuSo108 * ps108.tuSo108;
        int b108 = mauSo108 * ps108.mauSo108;
        return new PhanSo(a108, b108);
    }

    public PhanSo chiaPS(PhanSo ps108) {
        int a108 = tuSo108 * ps108.mauSo108;
        int b108 = mauSo108 * ps108.tuSo108;
        return new PhanSo(a108, b108);
    }

    private int timUSCLN(int a108, int b108) {
        int r108 = a108 % b108;
        while (r108 != 0) {
            a108 = b108;
            b108 = r108;
            r108 = a108 % b108;
        }
        return b108;
    }

    public boolean kiemTraToiGian() {
        if (timUSCLN(tuSo108, mauSo108) == 1) {
            return true;
        }
        return false;
    }

    public void toiGianPS() {
        int x108 = timUSCLN(tuSo108, mauSo108);
        tuSo108 /= x108;
        mauSo108 /= x108;
    }
}