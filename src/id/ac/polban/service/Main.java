package id.ac.polban.service;

import java.util.ArrayList;
import java.util.Scanner;
import id.ac.polban.model.Dokter;
import id.ac.polban.model.Pasien;
import id.ac.polban.model.RekamMedis;

public class Main {
    // Atribut private (Enkapsulasi)
    private static ArrayList<Dokter> daftarDokter = new ArrayList<>();
    private static ArrayList<Pasien> daftarPasien = new ArrayList<>();
    private static ArrayList<RekamMedis> daftarRekam = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Data awal
        initData();
        
        System.out.println("=== SISTEM RUMAH SAKIT ===");
        
        boolean running = true;
        while (running) {
            tampilkanMenu();
            int pilihan = input.nextInt();
            input.nextLine(); // consume newline
            
            switch (pilihan) {
                case 1:
                    tambahDokter();
                    break;
                case 2:
                    tambahPasien();
                    break;
                case 3:
                    buatRekamMedis();
                    break;
                case 4:
                    lihatDokter();
                    break;
                case 5:
                    lihatPasien();
                    break;
                case 6:
                    lihatRekamMedis();
                    break;
                case 7:
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        input.close();
    }
    
    // Method private untuk inisialisasi data
    private static void initData() {
        daftarDokter.add(new Dokter("D001", "Dr. Andi", "Kardiologi", 5));
        daftarDokter.add(new Dokter("D002", "Dr. Sari", "Anak", 3));
        
        daftarPasien.add(new Pasien("P001", "Budi", 30, "Demam"));
        daftarPasien.add(new Pasien("P002", "Siti", 25, "Batuk"));
    }
    
    // Method private untuk menampilkan menu
    private static void tampilkanMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Tambah Dokter");
        System.out.println("2. Tambah Pasien");
        System.out.println("3. Buat Rekam Medis");
        System.out.println("4. Lihat Dokter");
        System.out.println("5. Lihat Pasien");
        System.out.println("6. Lihat Rekam Medis");
        System.out.println("7. Keluar");
        System.out.print("Pilih: ");
    }
    
    // Method private untuk tambah dokter
    private static void tambahDokter() {
        System.out.print("ID Dokter: ");
        String id = input.nextLine();
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Spesialisasi: ");
        String spesialisasi = input.nextLine();
        System.out.print("Pengalaman (tahun): ");
        int pengalaman = input.nextInt();
        input.nextLine();
        
        Dokter dokter = new Dokter(id, nama, spesialisasi, pengalaman);
        daftarDokter.add(dokter);
        System.out.println("Dokter berhasil ditambahkan!");
    }
    
    // Method private untuk tambah pasien
    private static void tambahPasien() {
        System.out.print("ID Pasien: ");
        String id = input.nextLine();
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Umur: ");
        int umur = input.nextInt();
        input.nextLine();
        System.out.print("Keluhan: ");
        String keluhan = input.nextLine();
        
        Pasien pasien = new Pasien(id, nama, umur, keluhan);
        daftarPasien.add(pasien);
        System.out.println("Pasien berhasil ditambahkan!");
    }
    
    // Method private untuk buat rekam medis
    private static void buatRekamMedis() {
        System.out.print("ID Rekam: ");
        String idRekam = input.nextLine();
        System.out.print("ID Pasien: ");
        String idPasien = input.nextLine();
        System.out.print("ID Dokter: ");
        String idDokter = input.nextLine();
        System.out.print("Diagnosa: ");
        String diagnosa = input.nextLine();
        System.out.print("Obat: ");
        String obat = input.nextLine();
        
        RekamMedis rekam = new RekamMedis(idRekam, idPasien, idDokter, diagnosa, obat);
        daftarRekam.add(rekam);
        System.out.println("Rekam medis berhasil dibuat!");
    }
    
    // Method private untuk lihat dokter
    private static void lihatDokter() {
        System.out.println("\n=== DAFTAR DOKTER ===");
        for (Dokter dokter : daftarDokter) {
            dokter.tampilkanInfo();
        }
    }
    
    // Method private untuk lihat pasien
    private static void lihatPasien() {
        System.out.println("\n=== DAFTAR PASIEN ===");
        for (Pasien pasien : daftarPasien) {
            pasien.tampilkanInfo();
        }
    }
    
    // Method private untuk lihat rekam medis
    private static void lihatRekamMedis() {
        System.out.println("\n=== DAFTAR REKAM MEDIS ===");
        for (RekamMedis rekam : daftarRekam) {
            rekam.tampilkanRekam();
        }
    }
}