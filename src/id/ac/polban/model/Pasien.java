package id.ac.polban.model;

public class Pasien {
    // Atribut private (Enkapsulasi)
    private String idPasien;
    private String nama;
    private int umur;
    private String keluhan;
    
    // Constructor
    public Pasien(String idPasien, String nama, int umur, String keluhan) {
        this.idPasien = idPasien;
        this.nama = nama;
        this.umur = umur;
        this.keluhan = keluhan;
    }
    
    // Getter methods
    public String getIdPasien() {
        return idPasien;
    }
    
    public String getNama() {
        return nama;
    }
    
    public int getUmur() {
        return umur;
    }
    
    public String getKeluhan() {
        return keluhan;
    }
    
    // Setter methods dengan validasi
    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        }
    }
    
    public void setUmur(int umur) {
        if (umur > 0 && umur <= 120) {
            this.umur = umur;
        }
    }
    
    public void setKeluhan(String keluhan) {
        if (keluhan != null && !keluhan.isEmpty()) {
            this.keluhan = keluhan;
        }
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println("ID Pasien : " + idPasien);
        System.out.println("Nama      : " + nama);
        System.out.println("Umur      : " + umur + " tahun");
        System.out.println("Keluhan   : " + keluhan);
        System.out.println("----------------------------");
    }
}