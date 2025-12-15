package praktikumpbot10;

class KapalLaut extends Kendaraan {

    private int kapasitasPenumpang;

    KapalLaut(String nama, int kecepatan, int kapasitasPenumpang) {
        super(nama, kecepatan);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Kapasitas      : " + kapasitasPenumpang + " orang");
    }
}

