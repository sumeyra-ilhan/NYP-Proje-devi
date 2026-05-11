package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.cards.KrediKarti;
import java.util.ArrayList;
import java.util.Random;
import com.bank.app.accounts.*;

public class Musteri extends Kisi {
	
	private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.musteriNumarasi = String.valueOf(new Random().nextInt(900000) + 100000);
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();

    }
    // hesap ekleme metodu
    public void hesapEkle(String hesapTuru, double baslangicBakiyesi) {
        if (hesapTuru.equalsIgnoreCase("Vadesiz")) {
            this.hesaplar.add(new VadesizHesap(baslangicBakiyesi)); 
        } else if (hesapTuru.equalsIgnoreCase("Yatirim")) {
            this.hesaplar.add(new YatirimHesabi(baslangicBakiyesi)); 
        }
    }
    // kredi kartı ekleme metodu
    public void krediKartiEkle(double limit, double borc) {
        this.krediKartlari.add(new KrediKarti(limit, borc)); 
    }

    public void hesapSil(BankaHesabi hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("Bu işlem için öncelikle tüm bakiyenizi başka bir hesaba aktarınız."); 
        } else {
            this.hesaplar.remove(hesap); 
            System.out.println("Hesap başarıyla silindi.");
        }
    }

    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() == 0) {
            this.krediKartlari.remove(kart); 
            System.out.println("Kart başarıyla silindi.");
        } else {
            System.out.println("Lütfen öncelikle borç ödemesi yapınız."); 
        }
    }
   
    public String getMusteriNumarasi() { return musteriNumarasi; }
    public ArrayList<BankaHesabi> getHesaplar() { return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { return krediKartlari; }

    @Override
    public String toString() {
        return super.toString() + ", Müşteri No: " + musteriNumarasi;
    }
    // tüm işlemler bittiğinde özetini gösteren metot
    public void hesapOzetiGoster() {
        System.out.println("\n********** MÜŞTERİ HESAP ÖZETİ **********");
        System.out.println("Müşteri: " + getAd() + " " + getSoyad());
        System.out.println("Müşteri Numarası: " + musteriNumarasi);
        
        System.out.println("\n--- Hesap Bilgileri ---");
        if (hesaplar.isEmpty()) {
            System.out.println("Açık hesap bulunmamaktadır.");
        } else {
            for (BankaHesabi hesap : hesaplar) {
                System.out.println("- " + hesap.toString());
            }
        }
        
        System.out.println("\n--- Kredi Kartı Bilgileri ---");
        if (krediKartlari.isEmpty()) {
            System.out.println("Tanımlı kredi kartı bulunmamaktadır.");
        } else {
            for (KrediKarti kart : krediKartlari) {
                System.out.println("- " + kart.toString());
            }
        }
        System.out.println("*****************************************\n");
    }
    
}