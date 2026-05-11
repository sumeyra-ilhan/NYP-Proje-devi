package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

public class BankaPersoneli extends Kisi {
	
	private String personelID;
    private ArrayList<Musteri> musteriler;

    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        // PersonelID random oluşturma [cite: 36]
        this.personelID = String.valueOf(new Random().nextInt(9000) + 1000);
        this.musteriler = new ArrayList<>();

    }
    public String getPersonelID() { return personelID; }
    public ArrayList<Musteri> getMusteriler() { return musteriler; }

    @Override
    public String toString() {
        return super.toString() + ", Personel ID: " + personelID;
    }
}