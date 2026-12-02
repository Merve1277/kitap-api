package com.mrvgrg.kitapapi.model;

public class Kitap {
   private String ad;
   private String yazar;
   private double fiyat;



   public Kitap (String ad,String yazar,double fiyat){
       this.ad = ad;
       this.yazar = yazar;
       this.fiyat = fiyat;

   }

   public String getAd(){
       return ad;
   }

    public double getFiyat() {
        return fiyat;
    }

    public String getYazar() {
        return yazar;
    }


    public void setAd(String ad) {
        this.ad = ad;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }

    public Kitap() {
    }
}
