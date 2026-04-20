import test.Elektronik;
import test.Makanan;

public class Main{
    public static void main(String[] args) {
        Elektronik e = new Elektronik("mesin cuci", 100000.0, 1 ,1);

        e.setGaransi(12);
        e.tampilData();


        Makanan c = new Makanan("kebab", 1000000.0, 2 ,3);

        c.setExpired(2025);
        c.tampilData();
    }
}