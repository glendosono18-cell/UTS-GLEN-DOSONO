/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        IPSK kalkulator = new IPSK();
        System.out.print("Masukkan total mata kuliah yang diambil: ");
        int totalMK = scanner.nextInt();
        scanner.nextLine();
        for (int i = 1; i <= totalMK; i++) {
            System.out.println("\nData Mata Kuliah ke-" + i);
            System.out.print("Nama Mata Kuliah: ");
            String nama = scanner.nextLine();
            System.out.print("Jumlah SKS: ");
            int sks = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Nilai Huruf (contoh: A, A-, B+, dll): ");
            String nilai = scanner.nextLine();
            MKuliah mk = new MKuliah(nama, sks, nilai);
            kalkulator.tambahMK(mk);
        }
        kalkulator.tampilkanDetail();
        scanner.close();
    }
}