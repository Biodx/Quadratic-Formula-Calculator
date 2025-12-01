abstract class AbstractRoot {
    public void calculateRoots(double a, double b, double c) {
        double discriminant = b * b - 4 * a * c;
        System.out.println("\nDiscriminant: " + discriminant);
        computeRoots(a, b, c, discriminant);
    }

    protected abstract void computeRoots(double a, double b, double c, double discriminant);
}

class TwoRealRoots extends AbstractRoot {
    protected void computeRoots(double a, double b, double c, double discriminant) {
        double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
        double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
        System.out.println("\nTwo real roots: " + root1 + " and " + root2);
    }
}

class OneRealRoot extends AbstractRoot {
    protected void computeRoots(double a, double b, double c, double discriminant) {
        double root = -b / (2 * a);
        System.out.println("\nOne real root: " + root);
    }
}

class ComplexRoots extends AbstractRoot {
    protected void computeRoots(double a, double b, double c, double discriminant) {
        double real = -b / (2 * a);
        double imaginary = Math.sqrt(-discriminant) / (2 * a);
        System.out.println("\nComplex roots: " + real + " ± " + imaginary + "i");
    }
}

