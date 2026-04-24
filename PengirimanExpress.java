/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategypattern;

/**
 *
 * @author Asus Vivobook
 */
public class PengirimanExpress implements LayananPengiriman {
    @Override
    public double hitungOngkir(double berat) {
        return berat * 20000;
    }

    @Override
    public String getEstimasi() {
        return "1-2 Hari";
    }
}