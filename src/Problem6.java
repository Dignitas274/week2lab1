import java.util.Scanner;

public class Problem6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        int factorial = 1;
        System.out.print("Enter n (n>=0): ");
        n = scanner.nextInt();
        for (int i = 1; i <= n; i++){
            factorial *= i;
        }
        System.out.println(factorial);

        scanner.close();
    }
}
