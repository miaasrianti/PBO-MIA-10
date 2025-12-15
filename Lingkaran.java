package praktikumpbot10;

class Lingkaran extends Bentuk {
    double r;

    Lingkaran(double r) {
        this.r = r;
    }

    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}

