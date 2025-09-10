package id.ac.polban.model;

public class Dokter {
    // Atribut private (Enkapsulasi)
    private String idDokter;
    private String nama;
    private String spesialisasi;
    private int pengalaman;
    
    // Constructor
    public Dokter(String idDokter, String nama, String spesialisasi, int pengalaman) {
        this.idDokter = idDokter;
        this.nama = nama;
        this.spesialisasi = spesialisasi;
        this.pengalaman = pengalaman;
    }
    
    // Getter methods
    public String getIdDokter() {
        return idDokter;
    }
    
    public String getNama() {
        return nama;
    }
    
    public String getSpesialisasi() {
        return spesialisasi;
    }
    
    public int getPengalaman() {
        return pengalaman;
    }
    
    // Setter methods dengan validasi
    public void setNama(String nama) {
        if (nama != null && !nama.isEmpty()) {
            this.nama = nama;
        }
    }
    
    public void setSpesialisasi(String spesialisasi) {
        if (spesialisasi != null && !spesialisasi.isEmpty()) {
            this.spesialisasi = spesialisasi;
        }
    }
    
    public void setPengalaman(int pengalaman) {
        if (pengalaman >= 0) {
            this.pengalaman = pengalaman;
        }
    }
    
    // Method untuk menampilkan info
    public void tampilkanInfo() {
        System.out.println("ID Dokter    : " + idDokter);
        System.out.println("Nama         : " + nama);
        System.out.println("Spesialisasi : " + spesialisasi);
        System.out.println("Pengalaman   : " + pengalaman + " tahun");
        System.out.println("----------------------------");
    }
}