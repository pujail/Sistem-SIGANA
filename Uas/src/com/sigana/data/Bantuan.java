package com.sigana.data;

public class Bantuan {
    protected String tanggal;
    protected Donatur donatur; // Relasi dengan class Donatur

    public Bantuan(String tanggal, Donatur donatur) {
        this.tanggal = tanggal;
        this.donatur = donatur;
    }

    public void infoDistribusikan() {
        System.out.println("--- INFORMASI BANTUAN ---");
        System.out.println("Tanggal : " + this.tanggal);
        System.out.println("Donatur : " + this.donatur.getNama() + " (" + this.donatur.getNoHp() + ")");
    }
}