package Main;

import java.util.Scanner;
import model.Pengirim;
import factorypattern.LayananFactory;
import strategypattern.LayananPengiriman;
import service.*;
import Util.ResiGenerator;

public class UnisExpress {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginService = new Login();
        Pengiriman pengirimanService = new Pengiriman();
        Tracking trackingService = new Tracking();
        
        String resiAktif = ""; 
        boolean isRunning = true;

        System.out.println("=== SISTEM LOGISTICS UNISEXPRESS ===");
        
        // 1. MENU LOGIN
        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        if (!loginService.autentikasi(user, pass)) {
            return; // Berhenti jika login gagal
        }

        // 2. MENU UTAMA (Console Loop)
        while (isRunning) {
            System.out.println("\n----------------------------");
            System.out.println("       MENU UTAMA           ");
            System.out.println("----------------------------");
            System.out.println("1. Input Pengiriman");
            System.out.println("2. Membuat Resi (Auto)");
            System.out.println("3. Tracking Paket");
            System.out.println("4. Update Status");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu (1-5): ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Pengirim: ");
                    String nama = scanner.nextLine();
                    System.out.print("Berat (kg): ");
                    double berat = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Jenis Layanan (Reguler/Express/Sameday): ");
                    String jenis = scanner.nextLine();
                    
                    try {
                        LayananPengiriman lp = LayananFactory.createLayanan(jenis);
                        pengirimanService.setDetailPengiriman(new Pengirim(nama), lp);
                        pengirimanService.prosesPengiriman(berat);
                    } catch (Exception e) {
                        System.out.println("Gagal: " + e.getMessage());
                    }
                    break;

                case 2:
                    resiAktif = ResiGenerator.generateResi();
                    System.out.println("Resi Berhasil Dibuat: " + resiAktif);
                    break;

                case 3:
                    if (resiAktif.isEmpty()) {
                        System.out.print("Masukkan No Resi: ");
                        String inputResi = scanner.nextLine();
                        trackingService.cekStatus(inputResi);
                    } else {
                        trackingService.cekStatus(resiAktif);
                    }
                    break;

                case 4:
                    System.out.print("Masukkan Status Baru: ");
                    String statusBaru = scanner.nextLine();
                    trackingService.updateStatus(statusBaru);
                    break;

                case 5:
                    isRunning = false;
                    System.out.println("Keluar dari sistem...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        scanner.close();
    }
}