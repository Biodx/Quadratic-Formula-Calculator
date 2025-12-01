public class Main {
    public static void main(String[] args) {
        Value value = new Value();
        Discriminant discriminant = new Discriminant();

        value.getABC();

        discriminant.calculate(value.getA(), value.getB(), value.getC());
    }
}
