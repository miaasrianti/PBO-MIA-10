package praktikumpbot10;

class Pesawat extends Kendaraan {

    private int jumlahMesin;

    Pesawat(String nama, int kecepatan, int jumlahMesin) {
        super(nama, kecepatan);
        this.jumlahMesin = jumlahMesin;
    }

    @Override
    public void info() {
        super.info();
        System.out.println("Jumlah Mesin   : " + jumlahMesin);
    }
}

