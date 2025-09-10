package id.ac.polban.model;

public class RekamMedis {
    // Atribut private (Enkapsulasi)
    private String idRekam;
    private String idPasien;
    private String idDokter;
    private String diagnosa;
    private String obat;
    
    // Constructor
    public RekamMedis(String idRekam, String idPasien, String idDokter, 
                      String diagnosa, String obat) {
        this.idRekam = idRekam;
        this.idPasien = idPasien;
        this.idDokter = idDokter;
        this.diagnosa = diagnosa;
        this.obat = obat;
    }
    
    // Getter methods
    public String getIdRekam() {
        return idRekam;
    }
    
    public String getIdPasien() {
        return idPasien;
    }
    
    public String getIdDokter() {
        return idDokter;
    }
    
    public String getDiagnosa() {
        return diagnosa;
    }
    
    public String getObat() {
        return obat;
    }
    
    // Setter methods dengan validasi
    public void setDiagnosa(String diagnosa) {
        if (diagnosa != null && !diagnosa.isEmpty()) {
            this.diagnosa = diagnosa;
        }
    }
    
    public void setObat(String obat) {
        if (obat != null && !obat.isEmpty()) {
            this.obat = obat;
        }
    }
    
    // Method untuk menampilkan rekam medis
    public void tampilkanRekam() {
        System.out.println("ID Rekam  : " + idRekam);
        System.out.println("ID Pasien : " + idPasien);
        System.out.println("ID Dokter : " + idDokter);
        System.out.println("Diagnosa  : " + diagnosa);
        System.out.println("Obat      : " + obat);
        System.out.println("----------------------------");
    }
}