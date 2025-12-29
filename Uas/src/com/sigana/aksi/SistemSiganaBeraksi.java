package com.sigana.aksi;
import com.sigana.data.*;

public class SistemSiganaBeraksi {

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   SIGANA - SIAGA BENCANA ACEH   ");
        System.out.println("   Provinsi: " + PoskoBencana.PROVINSI); // Akses Final Static
        System.out.println("=========================================\n");

        PoskoBencana posko1 = new PoskoBencana("Posko Induk SerbaJadi", "Aceh Timur");
        PoskoBencana posko2 = new PoskoBencana("Posko Peureulak", "Aceh Timur");
        
        System.out.println("[INFO POSKO]");
        posko1.infoPosko();
        posko2.infoPosko();
        System.out.println("Total Posko Aktif saat ini: " + PoskoBencana.getTotalPosko());
        System.out.println();

        System.out.println("[INFO RELAWAN]");
        Relawan r1 = new Relawan("Teuku Wisnu"); // Konstruktor 1
        Relawan r2 = new Relawan("Cut Tari", "Tim Medis"); // Konstruktor 2
        r1.cekStatus();
        r2.cekStatus();
        System.out.println();

        System.out.println("[LOG DISTRIBUSI BANTUAN]");
        
        Donatur d1 = new Donatur("Fuzzail", "08123456789");
        Donatur d2 = new Donatur("Angga Firnanda", "08129876543");

        Bantuan bantuan1 = new BantuanUang("20-12-2025", d1, 5000000);
        Bantuan bantuan2 = new BantuanSembako("21-12-2025", d2, "Beras & Mie Instan", 50.0);

        bantuan1.infoDistribusikan();
        System.out.println("-----------------------------------------");
        bantuan2.infoDistribusikan();

        System.out.println("\n=========================================");
        System.out.println("Terima kasih, bantuan telah tercatat.");
    }
}