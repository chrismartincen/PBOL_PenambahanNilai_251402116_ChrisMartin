package org.Soal2;

public class NilaiKuis {
    public static void main(String[] args) {

        // Menyimpan nilai kuis dalam array
        int[] nilai = {70, 85, 90, 60, 75};

        // Variabel Nilai
        int total = 0;
        int tertinggi = nilai[0];
        int terendah = nilai[0];

        // Menghitung total dan mencari nilai tertinggi serta terendah
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }

        // Menghitung rata-rata
        double rataRata = (double) total / nilai.length;

        // Menampilkan hasil
        System.out.println("Rata-rata       : " + rataRata);
        System.out.println("Nilai tertinggi : " + tertinggi);
        System.out.println("Nilai terendah  : " + terendah);

        // Menentukan status kelulusan
        if (rataRata >= 70) {
            System.out.println("Status          : Lulus");
        } else {
            System.out.println("Status          : Remedial");
        }
    }
}
