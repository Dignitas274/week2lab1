import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.print("Enter the number n (n>=1): ");
        n = scanner.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++){
            sum += Math.pow(i, 2);
        }
        System.out.println(sum);

        scanner.close();
    }
}

