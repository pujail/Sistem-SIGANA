package com.sigana.data;

public class Donatur {
    private String nama;
    private String noHp;

    public Donatur(String nama, String noHp) {
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }
}