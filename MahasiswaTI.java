package praktikumpbot10;

class MahasiswaTI extends Mahasiswa2 {

    protected String jurusan;

    MahasiswaTI(String nama, String npm, String jurusan) {
        super(nama, npm);   // WAJIB panggil constructor superclass
        this.jurusan = jurusan;
    }

    public String info() {
        return "Nama    : " + nama +
               "\nNPM     : " + npm +
               "\nJurusan : " + jurusan;
    }
}

