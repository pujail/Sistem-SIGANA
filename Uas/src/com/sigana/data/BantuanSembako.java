package com.sigana.data;

public class BantuanSembako extends Bantuan {
    private String jenisBarang;
    private double beratKg;

    public BantuanSembako(String tanggal, Donatur donatur, String jenisBarang, double beratKg) {
        super(tanggal, donatur);
        this.jenisBarang = jenisBarang;
        this.beratKg = beratKg;
    }

    @Override
    public void infoDistribusikan() {
        super.infoDistribusikan();
        System.out.println("Jenis   : Bantuan Logistik/Barang");
        System.out.println("Item    : " + this.jenisBarang);
        System.out.println("Berat   : " + this.beratKg + " Kg");
        System.out.println("Status  : Siap diangkut truk ke lokasi.");
    }
}