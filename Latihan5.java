/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latihan5;

/**
 *
 * @author LOQ 11
 */import java.util.Scanner;
public class Latihan5 {

    public static void main(String[] args) {       
       Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah siswa: ");
        int jumlah = input.nextInt();

        double total = 0;

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Nilai siswa ke-" + i + ": ");
            double nilai = input.nextDouble();
            total += nilai;
        }

        double rata = total / jumlah;

        System.out.println("Rata-rata nilai = " + rata);
    }
}
    

