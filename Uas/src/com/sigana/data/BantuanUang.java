package com.sigana.data;

public class BantuanUang extends Bantuan {
    private double jumlahUang;

    public BantuanUang(String tanggal, Donatur donatur, double jumlahUang) {
        super(tanggal, donatur); // Panggil konstruktor induk
        this.jumlahUang = jumlahUang;
    }

    @Override
    public void infoDistribusikan() {
        super.infoDistribusikan(); // Jalankan info dasar dulu
        System.out.println("Jenis   : Bantuan Dana Tunai");
        System.out.printf("Nominal : Rp %,.2f%n", this.jumlahUang);
        System.out.println("Status  : Siap ditransfer ke rekening korban.");
    }
}