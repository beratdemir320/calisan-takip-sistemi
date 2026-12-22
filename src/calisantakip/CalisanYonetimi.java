package calisantakip;

import java.util.ArrayList;
import java.util.Scanner;

public class CalisanYonetimi {

    // 3 performans puanini 0-100 kontroluyle okur
    public static int[] puanlariOku(Scanner giris) {
        int[] puanlar = new int[Calisan.PERFORMANS_SAYISI];
        for (int i = 0; i < puanlar.length; i++) {
            System.out.print((i + 1) + ". performans puani: ");
            int puan = giris.nextInt();
            while (puan < 0 || puan > 100) {
                System.out.print("Gecersiz puan! 0-100 arasinda tekrar giriniz: ");
                puan = giris.nextInt();
            }
            puanlar[i] = puan;
        }
        giris.nextLine(); // buffer temizleme
        return puanlar;
    }

    public static void main(String[] args) {
        Scanner giris = new Scanner(System.in);
        ArrayList<Calisan> calisanlar = new ArrayList<>();
        int secim;

        do {
            System.out.println();
            System.out.println("------------- CALISAN TAKIP SISTEMI -------------");
            System.out.println("1 - Tam Zamanli Calisan Ekle");
            System.out.println("2 - Yari Zamanli Calisan Ekle");
            System.out.println("3 - Tum Calisanlari Listele");
            System.out.println("4 - Calisan Ara");
            System.out.println("5 - En Yuksek Maasa Sahip Calisani Goster");
            System.out.println("6 - Basarili Calisanlari Listele");
            System.out.println("7 - Toplam Calisan Sayisini Goster");
            System.out.println("0 - Programdan Cik");
            System.out.print("Seciminiz: ");
            secim = giris.nextInt();
            giris.nextLine(); // buffer temizleme

            switch (secim) {
                case 1: {
                    System.out.print("Calisan numarasi: ");
                    long no = giris.nextLong();
                    giris.nextLine();
                    System.out.print("Ad soyad: ");
                    String ad = giris.nextLine();
                    int[] puanlar = puanlariOku(giris);
                    System.out.print("Temel maas: ");
                    double temelMaas = giris.nextDouble();
                    System.out.print("Bonus: ");
                    double prim = giris.nextDouble();
                    giris.nextLine();

                    calisanlar.add(new TamZamanliCalisan(no, ad, puanlar, temelMaas, prim));
                    System.out.println("Tam zamanli calisan eklendi.");
                    break;
                }
                case 2: {
                    System.out.print("Calisan numarasi: ");
                    long no = giris.nextLong();
                    giris.nextLine();
                    System.out.print("Ad soyad: ");
                    String ad = giris.nextLine();
                    int[] puanlar = puanlariOku(giris);
                    System.out.print("Calisilan saat: ");
                    int saat = giris.nextInt();
                    System.out.print("Saatlik ucret: ");
                    double ucret = giris.nextDouble();
                    giris.nextLine();

                    calisanlar.add(new YariZamanliCalisan(no, ad, puanlar, saat, ucret));
                    System.out.println("Yari zamanli calisan eklendi.");
                    break;
                }
                case 3:
                    if (calisanlar.isEmpty()) {
                        System.out.println("Listede hic calisan yok.");
                    } else {
                        for (int i = 0; i < calisanlar.size(); i++) {
                            System.out.println("-------------------------------------");
                            calisanlar.get(i).bilgileriYazdir(); // polimorfizm
                        }
                    }
                    break;
                case 4: {
                    System.out.print("Aranacak calisan numarasi: ");
                    long arananNo = giris.nextLong();
                    giris.nextLine();

                    boolean bulundu = false;
                    for (int i = 0; i < calisanlar.size(); i++) {
                        if (calisanlar.get(i).getCalisanNo() == arananNo) {
                            calisanlar.get(i).bilgileriYazdir();
                            bulundu = true;
                            break;
                        }
                    }
                    if (!bulundu) {
                        System.out.println("Calisan bulunamadi.");
                    }
                    break;
                }
                case 5:
                    if (calisanlar.isEmpty()) {
                        System.out.println("Listede hic calisan yok.");
                    } else {
                        Calisan enYuksek = calisanlar.get(0);
                        for (int i = 1; i < calisanlar.size(); i++) {
                            if (calisanlar.get(i).maasHesapla() > enYuksek.maasHesapla()) {
                                enYuksek = calisanlar.get(i);
                            }
                        }
                        System.out.println("En yuksek maasa sahip calisan:");
                        enYuksek.bilgileriYazdir();
                    }
                    break;
                case 6: {
                    boolean varMi = false;
                    for (int i = 0; i < calisanlar.size(); i++) {
                        if (calisanlar.get(i).basariliMi()) {
                            System.out.println("-------------------------------------");
                            calisanlar.get(i).bilgileriYazdir();
                            varMi = true;
                        }
                    }
                    if (!varMi) {
                        System.out.println("Basarili calisan bulunamadi.");
                    }
                    break;
                }
                case 7:
                    System.out.println("Toplam calisan sayisi: " + Calisan.getCalisanSayisi());
                    break;
                case 0:
                    System.out.println("Programdan cikiliyor...");
                    break;
                default:
                    System.out.println("Gecersiz secim! Tekrar deneyiniz.");
            }
        } while (secim != 0);

        giris.close();
    }
}
