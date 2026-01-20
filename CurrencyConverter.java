import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Store exchange rates (example rates, you can update them)
        double usdToEur = 0.92;  // 1 USD = 0.92 EUR
        double usdToGbp = 0.79;  // 1 USD = 0.79 GBP
        double usdToJpy = 147.35; // 1 USD = 147.35 JPY

        // Step 2: Ask user for amount in USD
        System.out.print("Enter amount in USD: ");
        double amountUSD = scanner.nextDouble();

        // Step 3: Perform conversions
        double amountEUR = amountUSD * usdToEur;
        double amountGBP = amountUSD * usdToGbp;
        double amountJPY = amountUSD * usdToJpy;

        // Step 4: Print results neatly
        System.out.println("\nCurrency Conversion Results:");
        System.out.printf("USD: %.2f%n", amountUSD);
        System.out.printf("EUR: %.2f%n", amountEUR);
        System.out.printf("GBP: %.2f%n", amountGBP);
        System.out.printf("JPY: %.2f%n", amountJPY);

        scanner.close();
    }
}
