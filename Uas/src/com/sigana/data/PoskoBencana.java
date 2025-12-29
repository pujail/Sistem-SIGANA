package com.sigana.data;

public class PoskoBencana {
    
    private static int totalPosko = 0;

    public static final String PROVINSI = "Nanggroe Aceh Darussalam";

    private String namaPosko;
    private String lokasi;

    public PoskoBencana(String namaPosko, String lokasi) {
        this.namaPosko = namaPosko;
        this.lokasi = lokasi;
        
        totalPosko++;
    }

    public static int getTotalPosko() {
        return totalPosko;
    }

    public void infoPosko() {
        System.out.println("Posko: " + this.namaPosko + " (" + this.lokasi + ")");
    }
}