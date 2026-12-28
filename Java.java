import java.util.Scanner;

public class WeatherRecommendation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double temperature = sc.nextDouble();

        if (temperature > 35) {
            System.out.println("Weather: Hot");
            System.out.println("Suggestion: Stay hydrated.");
        } else if (temperature >= 25) {
            System.out.println("Weather: Warm");
            System.out.println("Suggestion: Go for a walk.");
        } else if (temperature >= 15) {
            System.out.println("Weather: Cool");
            System.out.println("Suggestion: Wear a light jacket.");
        } else {
            System.out.println("Weather: Cold");
            System.out.println("Suggestion: Wear warm clothes.");
        }

        sc.close();
    }
}
