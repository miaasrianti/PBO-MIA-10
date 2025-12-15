package praktikumpbot10;

class Kendaraan {

    protected String nama;
    protected int kecepatan;

    Kendaraan(String nama, int kecepatan) {
        this.nama = nama;
        this.kecepatan = kecepatan;
    }

    public void info() {
        System.out.println("Nama Kendaraan : " + nama);
        System.out.println("Kecepatan      : " + kecepatan + " km/jam");
    }
}

