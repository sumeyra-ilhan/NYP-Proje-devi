package com.bank.app.service;

import com.bank.app.people.BankaPersoneli;
import com.bank.app.people.Musteri;

public class BankaService {
    
    public void musteriAta(BankaPersoneli personel, Musteri musteri) {
        personel.getMusteriler().add(musteri);
        System.out.println(musteri.getAd() + " isimli müşteri, " + 
                           personel.getAd() + " isimli personele atandı.");
    }
}