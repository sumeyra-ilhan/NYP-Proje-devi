package com.bank.app.main;

import com.bank.app.people.*;
import com.bank.app.accounts.*;
import com.bank.app.cards.*;
import com.bank.app.service.BankaService;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BANKA SİSTEMİ TEST SENARYOSU BAŞLANGICI ===\n");

        Musteri musteri = new Musteri("Sümeyra", "İlhan", "sumeyra@btu.edu.tr", 10824367);
        BankaPersoneli personel = new BankaPersoneli("Arda", "Bilgi", "arda.bilgi@btu.edu.tr", 1208189);
        
        // müşterinin personele atanması işlemi 
        BankaService servis = new BankaService();
        servis.musteriAta(personel, musteri);
        System.out.println("Müşteri başarıyla oluşturuldu: " + musteri.toString());

        musteri.hesapEkle("Vadesiz", 0.0); 
        musteri.hesapEkle("Yatirim", 0.0);
        
        VadesizHesap vadesiz = (VadesizHesap) musteri.getHesaplar().get(0);
        YatirimHesabi yatirim = (YatirimHesabi) musteri.getHesaplar().get(1);
        System.out.println("Hesaplar açıldı: \n1. " + vadesiz + "\n2. " + yatirim);
        
        // para yatırma işlemi
        System.out.println("\n--- Para Yatırma İşlemi ---");
        vadesiz.setBakiye(8000.0); 
        System.out.println("Vadesiz hesaba 8000 TL yatırıldı. Güncel Bakiye: " + vadesiz.getBakiye());

        // para transferi işlemi
        System.out.println("\n--- Para Transferi İşlemi ---");
        vadesiz.paraTransferi(yatirim, 1286.0); 
        System.out.println("Transfer Sonrası:");
        System.out.println("Gönderen (Vadesiz) Bakiyesi: " + vadesiz.getBakiye());
        System.out.println("Alıcı (Yatırım) Bakiyesi: " + yatirim.getBakiye());

        // kredi kartı tanımlama ve ekleme işlemi
        System.out.println("\n--- Kredi Kartı Tanımlama ---");
        musteri.krediKartiEkle(32144.0, 2068.0); 
        KrediKarti kart = musteri.getKrediKartlari().get(0);
        System.out.println("Yeni Kart başarıyla Tanımlandı: " + kart.toString());

        // kart borcu ödeme işlemi
        System.out.println("\n--- Kart Borcu Ödeme ---");
        System.out.println("Ödeme öncesi borç: " + kart.getGuncelBorc());
        vadesiz.krediKartiBorcOdeme(kart, 375.0);
        System.out.println("375 TL ödeme yapıldı. Kalan borç: " + kart.getGuncelBorc());
        System.out.println("Vadesiz hesap yeni bakiye: " + vadesiz.getBakiye());

        // boş kalan hesabı silme işlemi
        System.out.println("\n--- Hesap Silme Testi ---");
        System.out.print("Vadesiz hesap siliniyor... Sonuç: ");
        musteri.hesapSil(vadesiz);

        // silme işlemi için hesabı boşaltma işlemi
        System.out.println("Yatırım hesabı bakiyesi sıfırlanıyor...");
        yatirim.setBakiye(0.0);
        System.out.print("Yatırım hesabı siliniyor... Sonuç: ");
        musteri.hesapSil(yatirim);

        
        System.out.println("\n=== TEST SENARYOSU TAMAMLANMIŞTIR, GÜNCEL ÖZET GÖSTERİLİYOR ===\n");
        System.out.println("Müşterinin güncel durumu özetleniyor...");
        musteri.hesapOzetiGoster(); 
        
        System.out.println("\n=== PROGRAM SONLANDIRILDI ===");
        
    } 
    
} 