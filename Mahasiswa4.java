package praktikumpbot10;

abstract class Mahasiswa4 {

    protected String nama;
    protected String npm;

    Mahasiswa4(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
    }

    // abstract method
    public abstract void tampilData();
}

