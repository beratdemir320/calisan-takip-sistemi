package calisantakip;

public class Calisan {

    protected long calisanNo;
    protected String adSoyad;
    protected int[] performansPuanlari;
    protected static int calisanSayisi = 0;
    public static final int PERFORMANS_SAYISI = 3;

    public Calisan(long calisanNo, String adSoyad, int[] performansPuanlari) {
        this.calisanNo = calisanNo;
        this.adSoyad = adSoyad;
        this.performansPuanlari = performansPuanlari.clone(); // dizinin kopyasi alinir
        calisanSayisi++;
    }

    public double performansOrtalamasiHesapla() {
        int toplam = 0;
        for (int i = 0; i < performansPuanlari.length; i++) {
            toplam += performansPuanlari[i];
        }
        return (double) toplam / performansPuanlari.length;
    }

    public int enYuksekPerformansiGetir() {
        int enYuksek = performansPuanlari[0];
        for (int i = 1; i < performansPuanlari.length; i++) {
            if (performansPuanlari[i] > enYuksek) {
                enYuksek = performansPuanlari[i];
            }
        }
        return enYuksek;
    }

    public boolean basariliMi() {
        return performansOrtalamasiHesapla() >= 70;
    }

    // Method overloading
    public boolean basariliMi(double sinir) {
        return performansOrtalamasiHesapla() >= sinir;
    }

    // Alt siniflarda override edilecek
    public double maasHesapla() {
        return 0;
    }

    public long getCalisanNo() {
        return calisanNo;
    }

    public void bilgileriYazdir() {
        System.out.println("Calisan No          : " + calisanNo);
        System.out.println("Ad Soyad            : " + adSoyad);
        System.out.print("Performans Puanlari : ");
        for (int i = 0; i < performansPuanlari.length; i++) {
            System.out.print(performansPuanlari[i] + " ");
        }
        System.out.println();
        System.out.printf("Performans Ortalamasi: %.2f%n", performansOrtalamasiHesapla());
        if (basariliMi()) {
            System.out.println("Basari Durumu       : Basarili");
        } else {
            System.out.println("Basari Durumu       : Basarisiz");
        }
    }

    public static int getCalisanSayisi() {
        return calisanSayisi;
    }
}
