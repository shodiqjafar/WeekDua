package test;

public class Makanan extends Produk{
    private  int masaExpired;
    private String kategori;

    public Makanan(String nama, double harga, int stok, int masaExpired){
        super(nama, harga, stok);
        this.masaExpired = masaExpired;
        this.kategori = kategori;
    }
    @Override
    public void tampilkanInfo(){
        System.out.println("[makanan]");
        super.tampilkanInfo();
        System.out.println("masa expired: " + masaExpired);
        System.out.println("kategori :" + kategori);
        
    }

    // overloading 
    // versi 1 - diskon otomatis jika beli >= 10
    public double hitungDiskon(int jumlahBeli){
        if (jumlahBeli >= 10) return hitungTotalHarga(jumlahBeli ) * 0.05;
        return 0;
    }
    public String getKategori(){
        return kategori;

    }
    
    // versi 2 - diskon dengan persentasi custom 
    public double hitungDiskon(int jumlahBeli, double persenDiskon){
        return hitungTotalHarga(jumlahBeli) * (persenDiskon / 100);
    }

    public double hitungHargaSetelahDiskon(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) - hitungDiskon(jumlahBeli);
    }
    public void setExpired (int masaExpired){
        this.masaExpired = masaExpired;
    }
}
