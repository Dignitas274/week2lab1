import java.util.Scanner;

public class Problem7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        int sum = 0;

        System.out.print("Enter the number n: ");
        n = scanner.nextInt();
        for (int i = 1; i <= n; i++){
            sum += n%10;
            System.out.println(sum);
        }




        scanner.close();
    }
}
