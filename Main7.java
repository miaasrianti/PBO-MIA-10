package praktikumpbot10;

public class Main7 {
    public static void main(String[] args) {

        Kendaraan k1 = new Mobil("Avanza", 180, 4);
        Kendaraan k2 = new Pesawat("Boeing 737", 900, 2);
        Kendaraan k3 = new KapalLaut("KM Kelud", 60, 1000);

        k1.info();
        System.out.println("----------------");
        k2.info();
        System.out.println("----------------");
        k3.info();
    }
}

