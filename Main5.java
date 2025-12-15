package praktikumpbot10;

public class Main5 {
    public static void main(String[] args) {

        MahasiswaTI2 mhs = new MahasiswaTI2(
                "Mia",
                "552012431",
                "Teknik Informatika"
        );

        // pakai setter
        mhs.setNama("Mia Asrianti Saidah");

        // output
        System.out.println(mhs.info());
    }
}
