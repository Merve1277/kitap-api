package com.mrvgrg.kitapapi.service;

import com.mrvgrg.kitapapi.model.Kitap;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class KitapService {
    private List<Kitap> kitaplar = new ArrayList<>();
    public Kitap kitapEkle(Kitap kitap){
        kitaplar.add(kitap);
        return kitap;
    }
    public List<Kitap> kitaplariGetir(){
        return kitaplar;
    }


}
