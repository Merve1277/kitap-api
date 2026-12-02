package com.mrvgrg.kitapapi.controller;

import com.mrvgrg.kitapapi.model.Kitap;
import com.mrvgrg.kitapapi.service.KitapService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class KitapController {
    private final KitapService kitapService;

    public KitapController(KitapService kitapService) {
        this.kitapService = kitapService;
    }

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
        return kitapService.kitaplariGetir();


    }
    @PostMapping("/kitaplar")
    public Kitap kitapEkle(@RequestBody Kitap kitap){
       return kitapService.kitapEkle(kitap);
    }

}
