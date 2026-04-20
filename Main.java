import test.Produk;

public class Main { 
    public static void main(String[] args) {
        Produk p = new Produk ( "indomie goreng", 5000, 100);
         
        System.out.println(p.getHarga());
        System.out.println(p.getNama());
        System.out.println(p.getStok());
        p.setHarga(10000.0);
        p.setStok(150);
        System.out.println(p.getHarga());
        System.out.println(p.getNama());
        System.out.println(p.getStok());
    }
}

//82e9bd