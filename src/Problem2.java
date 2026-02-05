public class Problem2 {
    public static void main(String[] args) {
        double r = (double)(Math.random()*11)+1;

        double circumference = 2*Math.PI*r;
        double area = Math.PI*r*r;
        System.out.printf("Circumference of the circle is %.2f\n", circumference);
        System.out.printf("Area of the circle is %.2f", area);

    }
}
