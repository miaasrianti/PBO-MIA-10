package praktikumpbot10;
class Mahasiswa3 {
    protected String nama;
    protected String npm;

    Mahasiswa3(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
    }

    // GETTER
    public String getNama() {
        return nama;
    }

    public String getNpm() {
        return npm;
    }

    // SETTER
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNpm(String npm) {
        this.npm = npm;
    }
}

