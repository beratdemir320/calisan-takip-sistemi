package calisantakip;

public class YariZamanliCalisan extends Calisan {

    private int calisilanSaat;
    private double saatlikUcret;

    public YariZamanliCalisan(long calisanNo, String adSoyad,
                            int[] performansPuanlari,
                            int calisilanSaat, double saatlikUcret) {
        super(calisanNo, adSoyad, performansPuanlari);
        this.calisilanSaat = calisilanSaat;
        this.saatlikUcret = saatlikUcret;
    }

    @Override
    public double maasHesapla() {
        return calisilanSaat * saatlikUcret;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Calisan Turu        : Yari Zamanli");
        System.out.println("Calisilan Saat      : " + calisilanSaat);
        System.out.printf("Saatlik Ucret       : %.2f TL%n", saatlikUcret);
        System.out.printf("Toplam Maas         : %.2f TL%n", maasHesapla());
    }
}
