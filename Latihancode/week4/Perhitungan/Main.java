import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        int n = sc.nextInt();

        CekNilai cek = new CekNilai(n);

        System.out.println("Status: " + cek.status());
        System.out.println("Grade : " + cek.grade());
    }
}

