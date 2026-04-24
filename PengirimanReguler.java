/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypattern;

/**
 *
 * @author Asus Vivobook
 */
public class PengirimanReguler implements LayananPengiriman {
    @Override
    public double hitungOngkir(double berat) {
        return berat * 10000;
    }

    @Override
    public String getEstimasi() {
        return "3-5 Hari";
    }
}