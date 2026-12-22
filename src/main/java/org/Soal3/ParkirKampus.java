package org.Soal3;

public class ParkirKampus {

    // Method untuk menghitung biaya parkir
    static int hitungBiaya(int jam) {
        int biaya;

        // Percabangan If-Else untuk beberapa kondisi biaya parkir tergantung berapa jam
        if (jam <= 1) {
            biaya = 3000;
        } else {
            biaya = 3000 + (jam - 1) * 2000;
        }

        // Biaya maksimal Rp15.000
        if (biaya > 15000) {
            biaya = 15000;
        }
        return biaya;
    }

    public static void main(String[] args) {

        // untuk memanggil method
        int motor1 = hitungBiaya(1);
        int motor2 = hitungBiaya(4);
        int motor3 = hitungBiaya(10);

        // Untuk menhitung total pendapatan
        int total = motor1 + motor2 + motor3;

        // untuk menampilkan Hasil Pendapatan dan total-nya
        System.out.println("Motor 1 (1 jam)  : Rp" + motor1);
        System.out.println("Motor 2 (4 jam)  : Rp" + motor2);
        System.out.println("Motor 3 (10 jam) : Rp" + motor3);
        System.out.println("Total pendapatan : Rp" + total);
    }
}
