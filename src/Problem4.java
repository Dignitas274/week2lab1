import java.util.Scanner;

public class Problem4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double weight;
        double height;
        double BMI;
        System.out.print("Enter your weight (kilograms): ");
        weight = scanner.nextDouble();
        System.out.print("Enter your height (meters): ");
        height = scanner.nextDouble();
        BMI = weight / (height*height);
        if (BMI < 18.5){
            System.out.printf("%.2f -- Underweight", BMI);
        } else if (BMI >= 18.5 && BMI <= 24.9){
            System.out.printf("%.2f -- Normal weight", BMI);
        } else if (BMI >= 25 && BMI <= 29.9) {
            System.out.printf("%.2f -- Overweight", BMI);
        } else if (BMI >= 30) {
            System.out.printf("%.2f -- Obese", BMI);
        }

        scanner.close();
    }
}
