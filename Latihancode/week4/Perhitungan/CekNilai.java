package week4.kalkulator.Perhitungan;

public class CekNilai {
    int nilai;

    CekNilai(int nilai) {
        this.nilai = nilai;
    }

    String status() {
        if (nilai >= 60) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    String grade() {
        if (nilai >= 85) {
            return "A";
        } else if (nilai >= 70) {
            return "B";
        } else if (nilai >= 60) {
            return "C";
        } else if (nilai >= 50) {
            return "D";
        } else if (nilai >= 0) {
            return "E";
        } else {
            return "Nilai tidak valid";
        }
    }
}

