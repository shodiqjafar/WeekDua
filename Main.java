import test.Elektronik;
import test.Makanan;

public class Main{
    public static void main(String[] args) {

        Elektronik laptop = new Elektronik ("laptop Asus ", " asus", 8500000, 10, 2);
        Elektronik hp = new Elektronik("hp samsung", " iphone ",  500000000, 15, 2);
        Makanan indomie = new Makanan("indomie goreng" , 3500, 100, 2040 );
        Makanan roti = new Makanan("sari roti", 4000, 500, 2050);

        // overriding - satu nama untuk semua 
        System.out.println("DAFTAR PRODUK");
        laptop.tampilkanInfo();
        hp.tampilkanInfo();
        indomie.tampilkanInfo();
        roti.tampilkanInfo();

        System.out.println("       RINCIAN PAJAK ELEKTRONIK               ");


        double pajakLaptop = laptop.hitungPajak(1);
        double totalLaptop = laptop.hitungHargaSetelahPajak(1);
        System.out.println("laptop x1 ( PPN standart 11%");
        System.out.println("subtotal : rp" + laptop.hitungTotalHarga(1));
        System.out.println("pajak : rp " + pajakLaptop);
        System.out.println(" total : rp " + totalLaptop);


        // versi 2 - pajak cstom 5% 
        double pajakHPCustom = hp.hitungPajak(1);
        double totalhp = hp.hitungPajak(1);
         System.out.println("HP iphone ( pajak custom 5%");
        System.out.println("subtotal : rp" + hp.hitungTotalHarga(2));
        System.out.println("pajak : rp " + pajakHPCustom);
        System.out.println(" total : rp " + (hp.hitungTotalHarga(2)+ pajakHPCustom));

        // overloading 
        System.out.println("\n ==== rincian diskon makanan ");
        System.out.println(" indomie x10 (diskon otomatis )");
        System.out.println("subtotal : rp" + hp.hitungTotalHarga(10));
        System.out.println("diskon : rp " + indomie.hitungDiskon(10));
        System.out.println(" total : rp " + indomie.hitungHargaSetelahDiskon(10)) ;


        // versi 2
        System.out.println("\nroti n5 (diskon custom 15%) ");
        System.out.println("subtotal : rp" + roti.hitungTotalHarga(5));
        System.out.println("diskon : rp " + roti.hitungDiskon(5));
        System.out.println("total : rp " + (roti.hitungTotalHarga(5)- roti.hitungDiskon(5,15)));


        // transsaksi
        System.out.println("=====TRANSAKSI======");
        laptop.beli(1);
        hp.beli(1);
        indomie.beli(1);
        roti.beli(1);







        
}
}                                          