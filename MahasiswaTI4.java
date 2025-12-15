package praktikumpbot10;

class MahasiswaTI4 extends Mahasiswa4 {

    private String jurusan;

    MahasiswaTI4(String nama, String npm, String jurusan) {
        super(nama, npm);
        this.jurusan = jurusan;
    }

    @Override
    public void tampilData() {
        System.out.println("Nama    : " + nama);
        System.out.println("NPM     : " + npm);
        System.out.println("Jurusan : " + jurusan);
    }
}
