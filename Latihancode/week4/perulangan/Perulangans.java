package week4.perulangan;
import java.util.Scanner;

public class Perulangans {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah minggu: ");
        int minggu = sc.nextInt();

        int tabungan = 0;

        System.out.println("Tabungan dengan for:");
        for (int i = 1; i <= minggu; i++) {
            tabungan += 50000;
            System.out.println("Minggu ke-" + i + " : Rp " + tabungan);
        }

        tabungan = 0;
        int j = 1;
        System.out.println("\nTabungan dengan while:");
        while (j <= minggu) {
            tabungan += 50000;
            System.out.println("Minggu ke-" + j + " : Rp " + tabungan);
            j++;
        }
    }
}

