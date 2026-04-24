/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Asus Vivobook
 */
public class Tracking {
    private String statusSaatIni = "Paket sedang diproses di Gudang Transit.";

    public void cekStatus(String nomorResi) {
        if (nomorResi != null && nomorResi.startsWith("UNIS-")) {
            System.out.println("Nomor Resi: " + nomorResi);
            System.out.println("Status     : " + statusSaatIni);
        } else {
            System.out.println("Nomor Resi tidak valid!");
        }
    }

    public void updateStatus(String statusBaru) {
        this.statusSaatIni = statusBaru;
        System.out.println("Status berhasil diperbarui!");
    }
}