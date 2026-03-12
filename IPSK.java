/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;

public class IPSK{
    private ArrayList<MKuliah> daftarMK;
    public IPSK(){
        daftarMK = new ArrayList<>();
    }
    public void tambahMK(MKuliah mk){
        daftarMK.add(mk);
    }
    public double hitungTotalMutu(){
        double total = 0;
        for (MKuliah mk : daftarMK){
            total += mk.hitungNilaiMutu();
        }
        return total;
    }
    public int hitungTotalSKS(){
        int total = 0;
        for (MKuliah mk : daftarMK){
            total += mk.getSks();
        }
        return total;
    }
    public double hitungIPS(){
        int totalSKS = hitungTotalSKS();
        if (totalSKS == 0){
            return 0;
        }
        return hitungTotalMutu() / totalSKS;
    }
    public void tampilkanDetail() {
        System.out.println("\n=== Detail Mata Kuliah ===");
        for (MKuliah mk : daftarMK) {
            System.out.printf("%s (SKS: %d, Nilai: %s, Bobot: %.2f, Mutu: %.2f)%n",
                    mk.getNama(), mk.getSks(), mk.getNilaiHuruf(),
                    mk.getNilaiAngka(), mk.hitungNilaiMutu());
        }
        System.out.printf("%nTotal SKS: %d", hitungTotalSKS());
        System.out.printf("%nTotal Nilai Mutu: %.2f", hitungTotalMutu());
        System.out.printf("%nIndeks Prestasi Semester (IPS): %.2f%n", hitungIPS());
    }
}