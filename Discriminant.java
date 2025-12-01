class Discriminant {
    public void calculate(double a, double b, double c) {
        double discriminant = b * b - 4 * a * c;
        AbstractRoot rootCalculator;

        if (discriminant > 0) {
            rootCalculator = new TwoRealRoots();
        }

        else if (discriminant == 0) {
            rootCalculator = new OneRealRoot();
        }

        else {
            rootCalculator = new ComplexRoots();
        }

        rootCalculator.calculateRoots(a, b, c);
    }
}
