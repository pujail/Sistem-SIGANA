package com.sigana.data;

public class Relawan {
    private String nama;
    private String peran;

    public Relawan(String nama) {
        this.nama = nama;
        this.peran = "Relawan Umum";
    }

    public Relawan(String nama, String peran) {
        this.nama = nama;
        this.peran = peran;
    }

    public void cekStatus() {
        System.out.println("Relawan: " + this.nama + " | Tugas: " + this.peran);
    }
}