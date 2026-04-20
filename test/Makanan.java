package test;

public class Makanan extends Produk{
    private  int masaExpired;

    public Makanan(String nama, double harga, int stok, int masaExpired){
        super(nama, harga, stok);
        this.masaExpired = masaExpired;
    }
    
    public void tampilData(){
        super.tampilkanInfo();
        System.out.println("masa expired: " + masaExpired);

        
    }
    public void setExpired (int masaExpired){
        this.masaExpired = masaExpired;
    }
}
