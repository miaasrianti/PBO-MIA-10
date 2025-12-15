package praktikumpbot10;

class Mobil extends Kendaraan {

    private int jumlahPintu;

    Mobil(String nama, int kecepatan, int jumlahPintu) {
        super(nama, kecepatan);
        this.jumlahPintu = jumlahPintu;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jumlah Pintu   : " + jumlahPintu);
    }
}
