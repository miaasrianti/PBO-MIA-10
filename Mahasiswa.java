package praktikumpbot10;

class Mahasiswa {
    protected String nama;
    protected String npm;

    Mahasiswa(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
    }

    public String info() {
        return "Nama : " + nama + "\nNPM  : " + npm;
    }
}
