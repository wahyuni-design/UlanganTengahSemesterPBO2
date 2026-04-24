/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Asus Vivobook
 */
public abstract class Pengguna {
    protected String nama;
    public Pengguna(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
}