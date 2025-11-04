import java.util.*;

public class ScaleneChecker {

    public String checkTriangle(double a, double b, double c) {

        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            return "Does not form a Triangle";
        }

        if (a != b && a != c && b != c) {
            return "Scalene Triangle";
        } else {
            return "Forms a triangle but not Scalene";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the three sides of the triangle:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        ScaleneChecker triangle = new ScaleneChecker();

        String result = triangle.checkTriangle(a, b, c);
        System.out.println("Result: " + result);
        sc.close();

    }
}
