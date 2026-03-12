/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author asus
 */
public class MKuliah {
    private String nama;
    private int sks;
    private String nilaiHuruf;
    public MKuliah(String nama, int sks, String nilaiHuruf){
        this.nama = nama;
        this.sks = sks;
        this.nilaiHuruf = nilaiHuruf;
    }
    public String getNama(){
        return nama;
    }
    public int getSks(){
        return sks;
    }
    public String getNilaiHuruf(){
        return nilaiHuruf;
    }
    public double getNilaiAngka(){
        String huruf = nilaiHuruf.toUpperCase();
        switch (huruf){
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            case "E": return 0.0;
            default: return 0.0;
        }
    }
    public double hitungNilaiMutu(){
        return getNilaiAngka() * sks;
    }
}