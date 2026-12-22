package calisantakip;

public class TamZamanliCalisan extends Calisan {

    private double temelMaas;
    private double prim;

    public TamZamanliCalisan(long calisanNo, String adSoyad,
                            int[] performansPuanlari,
                            double temelMaas, double prim) {
        super(calisanNo, adSoyad, performansPuanlari);
        this.temelMaas = temelMaas;
        this.prim = prim;
    }

    @Override
    public double maasHesapla() {
        return temelMaas + prim;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Calisan Turu        : Tam Zamanli");
        System.out.printf("Temel Maas          : %.2f TL%n", temelMaas);
        System.out.printf("Bonus               : %.2f TL%n", prim);
        System.out.printf("Toplam Maas         : %.2f TL%n", maasHesapla());
    }
}
