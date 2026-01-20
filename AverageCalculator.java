import java.util.Scanner;

public class AverageCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double total = 0;
		int count = 0;
		
		System.out.print("Enter positive numbers(-1 to stop): ");
		double num = sc.nextDouble();
		
		while(num != -1) {
			total += num;
			count++;
			num = sc.nextDouble();
		}
		
		double avg = (count == 0) ? 0 : total / count;
		System.out.println("Average = " + avg);
		sc.close();
	}
}