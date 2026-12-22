import java.util.ArrayList;

// Harcamaları kontrol eden sınıf
public class ButceYonetici {
    private ArrayList<Harcama> harcamaListesi;

    public ButceYonetici() {
        this.harcamaListesi = new ArrayList<>();
    }

    public void harcamaEkle(Harcama h) {
        harcamaListesi.add(h);
    }

    public void harcamaSil(int index) {
        if (index >= 0 && index < harcamaListesi.size()) {
            harcamaListesi.remove(index);
        }
    }

    public double toplamHarcamaHesapla() {
        double toplam = 0;
        for (Harcama h : harcamaListesi) {
            toplam += h.getTutar();
        }
        return toplam;
    }

    public ArrayList<Harcama> getListe() {
        return harcamaListesi;
    }
}
