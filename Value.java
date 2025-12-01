import java.util.Scanner;
import java.util.InputMismatchException;

class Value {
    private double a, b, c;

    public void getABC() {
        Scanner input = new Scanner(System.in);

        a = getValidNumber("Enter value for a: ", input);
        while (a == 0) {
            Message message = new Message();
            message.displayMessage();
            a = getValidNumber("Enter value for a: ", input);
        }

        b = getValidNumber("Enter value for b: ", input);

        c = getValidNumber("Enter value for c: ", input);
    }

    private double getValidNumber(String prompt, Scanner input) {
        while (true) {
            System.out.print(prompt);
            try {
                return input.nextDouble();
            }

            catch (InputMismatchException e) {
                input.next();
                Number error = new Number();
                error.displayError();
            }
        }
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }
}
