package org.Soal1;

import java.util.Scanner;

public class WarungKopi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variabel harga
        int hargaKopi = 5000;
        int hargaTeh = 3000;

        // Input jumlah pembelian
        System.out.print("Jumlah kopi  : ");
        int jumlahKopi = input.nextInt();

        System.out.print("Jumlah teh   : ");
        int jumlahTeh = input.nextInt();

        // Menghitung total harga
        int totalHarga = (hargaKopi * jumlahKopi) +
                (hargaTeh * jumlahTeh);

        // Menghitung diskon
        int diskon = 0;

        // Kondisi If-Else Diskon
        if (totalHarga >= 50000) {
            diskon = totalHarga * 10 / 100;
        } else {
            diskon = 0;
        }

        // Menghitung total pembayaran
        int totalBayar = totalHarga - diskon;

        // Menampilkan hasil
        System.out.println("Total harga  : Rp" + totalHarga);
        System.out.println("Diskon       : Rp" + diskon);
        System.out.println("Total bayar  : Rp" + totalBayar);

        input.close();
    }
}