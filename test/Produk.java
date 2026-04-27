package test;

import java.net.Socket;


public class Produk {
    private String nama;
    private double harga;
    private int stok;

    public Produk(String nama, double harga, int stok){
        this.nama  = nama;
        this.harga  = harga;
        this.stok = stok;
        
    }
    public double getHarga(){
        return harga;
    }

    public int getStok(){
        return stok;
    }

     public String getNama(){
        return nama;
    }

    public void setHarga(double harga){
        this.harga = harga;

    }
    public void setStok(int stok){
        this.stok = stok;
        
    }

    public double hitungTotalHarga(int jumlah){
        return harga * jumlah;
    }
    public void beli(int jumlahbeli){
        if (jumlahbeli <= 0){
            System.out.println("jumlah beli harus lebih dari 0!");
            return;
        }
        if (jumlahbeli > stok){
            System.out.println("stock " + nama + "tidak cukup! tersisa:  " + stok);
            return;
        }
        stok -= jumlahbeli;
    }

    public void tampilkanInfo(){
        System.out.println("produk" + nama);
        System.out.println("harga" + harga);
        System.out.println("stok" + stok);
        System.out.println("-------------------------");
    }
}