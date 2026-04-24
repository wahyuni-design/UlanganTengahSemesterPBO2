/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factorypattern;

/**
 *
 * @author Asus Vivobook
 */
import strategypattern.*;

public class LayananFactory {
    public static LayananPengiriman createLayanan(String jenis) {
        if (jenis == null) return null;
        
        return switch (jenis.toLowerCase()) {
            case "reguler" -> new PengirimanReguler();
            case "express" -> new PengirimanExpress();
            case "sameday" -> new PengirimanSameDay();
            default -> throw new IllegalArgumentException("Jenis layanan tidak dikenal!");
        };
    }
}