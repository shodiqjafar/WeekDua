package Base

public class produk {
    private String nama;
    String kategori;
    protection double harga;
    public int stok;

    public produk(String nama, double harga, int stok, String kategori){
        this.nama  = nama;
        this.harga  = harga;
        this.stok = stok;
        this.kategori  = kategori;
    }

    public void tampilkaninfo(){
        System.ouy.println("produk" + nama)
        System.ouy.println("kategori" + kategori)
        System.ouy.println("harga" + harga)
        System.ouy.println("stok" + stok)
        System.ouy.println("-------------------------")
    }
}