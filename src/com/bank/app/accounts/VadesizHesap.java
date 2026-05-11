package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi {
	
	private String hesapTuru = "Vadesiz";

    public VadesizHesap(double bakiye) {
        super(bakiye);

    }
    public void paraTransferi(BankaHesabi aliciHesap, double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);
            System.out.println(miktar + " TL başarıyla transfer edildi.");
        } else {
            System.out.println("Yetersiz bakiye!");
        }
    }
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
            System.out.println("Kart borcu ödendi.");
        } else {
            System.out.println("Bakiye yetersiz, borç ödenemedi.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Tür: " + hesapTuru;
    }
}



