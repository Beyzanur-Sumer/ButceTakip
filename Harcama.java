// Harcama bilgilerini tutan sınıf
public class Harcama {
    private String baslik;
    private double tutar;
    private String kategori;

    public Harcama(String baslik, double tutar, String kategori) {
        this.baslik = baslik;
        this.tutar = tutar;
        this.kategori = kategori;
    }

    public String getBaslik() { return baslik; }
    public double getTutar() { return tutar; }
    public String getKategori() { return kategori; }
}
