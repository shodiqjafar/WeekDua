package test;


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

    public void kurangStok(int jumlah){
        if(jumlah > stok ){
            System.out.println("melebihi stok ");
        } else{
            stok = stok -jumlah;
        }
        
    }
    public void tampilkanInfo(){
        System.out.println("produk" + nama);
        System.out.println("harga" + harga);
        System.out.println("stok" + stok);
        System.out.println("-------------------------");
    }
}