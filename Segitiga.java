package praktikumpbot10;

class Segitiga extends Bentuk {
    double alas, tinggi;

    Segitiga(double a, double t) {
        alas = a;
        tinggi = t;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}
