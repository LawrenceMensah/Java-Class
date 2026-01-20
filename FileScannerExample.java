import java.io.File;
import java.util.Scanner;

public class FileScannerExample {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("data.txt"));
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
    }
}