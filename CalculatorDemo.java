class Calculator {
    private double num1;
    private double num2;

   
    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

   
    public double add() {
        return num1 + num2;
    }

    public double subtract() {
        return num1 - num2;
    }

    public double multiply() {
        return num1 * num2;
    }

    public double divide() {
        if (num2 != 0)
            return num1 / num2;
        else
            throw new ArithmeticException("Division by zero is not allowed");
    }

    public double modulus() {
        return num1 % num2;
    }
}

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator(20, 6);

        System.out.println("Addition: " + calc.add());
        System.out.println("Subtraction: " + calc.subtract());
        System.out.println("Multiplication: " + calc.multiply());
        System.out.println("Division: " + calc.divide());
        System.out.println("Modulus: " + calc.modulus());
    }

}
