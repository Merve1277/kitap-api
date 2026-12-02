package com.mrvgrg.kitapapi.controller;

import com.mrvgrg.kitapapi.model.Kitap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class KitapController {
    @GetMapping("/kitaplar")
    public String kitaplariGetir(){
        return ("kitap listesine hosgeldiniz!");
    }
    @GetMapping("/kitap")
    public Kitap ornekKitapGetir(){
        return new Kitap("1984","George orwell",200.0);

    }
    @GetMapping("/kitap-listesi")
    public List<Kitap> kitapListesiniGetir(){
        Kitap kitap1 = new Kitap("kurk mantolu madonna","sabahattin ali",150.0);
        Kitap kitap2 = new Kitap("derin tarih","borsa istanbul",300.0);
        return List.of(kitap1,kitap2);

    }
    @PostMapping("/kitaplar")
    public Kitap kitapEkle(@RequestBody Kitap kitap){
       return kitap;
    }

}
