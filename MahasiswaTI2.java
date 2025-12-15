package praktikumpbot10;

class MahasiswaTI2 extends Mahasiswa3 {

    protected String jurusan;

    MahasiswaTI2(String nama, String npm, String jurusan) {
        super(nama, npm);
        this.jurusan = jurusan;
    }

    public String info() {
        return "Nama    : " + getNama() +
               "\nNPM     : " + getNpm() +
               "\nJurusan : " + jurusan;
    }
}

