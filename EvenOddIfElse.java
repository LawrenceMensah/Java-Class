//EvenOddIfElse.java
import java.util.Scanner;
public class EvenOddIfElse{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter integer: ");
		int n = sc.nextInt();

		if(n % 2 == 0) {
			System.out.println(n + " is even");
		}else{
			System.out.println(n + "is odd");
		}

		//closing scanner
		sc.close();
	}
}