import java.util.Scanner;

class ConverterEngine {

    // Static exchange rates (to INR)
    public static final double USD_TO_INR = 83.0;
    public static final double EUR_TO_INR = 90.0;
    public static final double GBP_TO_INR = 105.0;

    // Convert method (ONLY to INR)
    public static double convert(double amount, String currencyType) {

        currencyType = currencyType.toUpperCase();

        if (currencyType.equals("USD")) {
            return amount * USD_TO_INR;
        } 
        else if (currencyType.equals("EUR")) {
            return amount * EUR_TO_INR;
        } 
        else if (currencyType.equals("GBP")) {
            return amount * GBP_TO_INR;
        } 
        else {
            return -1; // invalid currency
        }
    }
}

public class CurrencyConverterDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Currency (USD / EUR / GBP): ");
        String currency = sc.next();

        double result = ConverterEngine.convert(amount, currency);

        if (result == -1) {
            System.out.println("Invalid currency type entered. Please use USD, EUR, or GBP.");
        } else {
            System.out.printf("Converted Amount in INR: %.2f\n", result);
        }

        sc.close();
    }
}