package com.bank.app.accounts;

public class YatirimHesabi extends BankaHesabi {
	
	private String hesapTuru = "Yatirim";

    public YatirimHesabi(double bakiye) {
        super(bakiye);
    }

    public void paraEkle(double miktar) {
        setBakiye(getBakiye() + miktar);
        System.out.println(miktar + " TL yatırım hesabına eklendi.");
    }

    public void paraCek(double miktar) {
        if (getBakiye() >= miktar) {
            setBakiye(getBakiye() - miktar);
            System.out.println(miktar + " TL yatırım hesabından çekildi.");
        } else {
            System.out.println("Yetersiz bakiye!");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Tür: " + hesapTuru;
    }

}
