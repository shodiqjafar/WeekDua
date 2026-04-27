package test;

public class Elektronik extends Produk{
    private  int masaGaransi;
    private String merk;
    private static final double PPN = 0.11;

    public Elektronik(String nama,String merk, double harga, int stok, int masaGaransi){
        super(nama, harga, stok);
        this.masaGaransi = masaGaransi;
        this.merk = merk;
    }
    @Override
    public void tampilkanInfo(){
        tampilkanInfo();
        System.out.println("masa garansi: " + masaGaransi);

        
    }
    public void setGaransi (int masaGaransi){
        this.masaGaransi = masaGaransi;
    }
    public void merk (String merk){
        this.merk = merk;
    }

    public double hitungPajak(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) * PPN;
    }
    // versi 2
    public double hitungpajak(int jumlahBeli, double persenPajak){
        return hitungTotalHarga(jumlahBeli) * (persenPajak/100);
    }
    public double hitungHargaSetelahPajak(int jumlahBeli){
        return hitungTotalHarga(jumlahBeli) + hitungPajak(jumlahBeli);
    }
}
