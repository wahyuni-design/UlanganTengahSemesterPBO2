/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Asus Vivobook
 */
import model.Pengguna;

public class Login {
    public boolean autentikasi(String username, String password) {
        // Simulasi logika login sederhana
        if (username.length() > 3 && password.equals("admin123")) {
            System.out.println("Login Berhasil! Selamat datang, " + username);
            return true;
        } else {
            System.out.println("Login Gagal! Periksa kembali kredensial Anda.");
            return false;
        }
    }
}