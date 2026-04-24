package service;

import strategypattern.LayananPengiriman;
import model.Pengirim;

public class Pengiriman {
    private Pengirim pengirim;
    private LayananPengiriman layanan;

    public void setDetailPengiriman(Pengirim pengirim, LayananPengiriman layanan) {
        this.pengirim = pengirim;
        this.layanan = layanan;
    }

    public void prosesPengiriman(double berat) {
        System.out.println("\n--- Konfirmasi Pengiriman UnisExpress ---");
        System.out.println("Nama Pengirim  : " + pengirim.getNama());
        System.out.println("Layanan        : " + layanan.getClass().getSimpleName());
        System.out.println("Estimasi Tiba  : " + layanan.getEstimasi());
        System.out.println("Biaya Ongkir   : Rp" + layanan.hitungOngkir(berat));
    }
}