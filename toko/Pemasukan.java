package toko;

import base.Produk;

class Pemasukan extends Produk {
    private double totalpemasukan;

    public Pemasukan(String nama, double harga, int stok, String kategori ){
        super(nama, harga, stok, kategori );
        this.totalpemasukan = 0;
    }

    void tambahpemasukan(int jumlah){
        if (jumlah <= stok){
            totalpemasukan += jumlah * harga;
            stok -= jumlah;
        }else{
            System.out.println("stok tidak sukup");
        }
    }
}
