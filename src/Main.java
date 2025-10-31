import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Unit Converter");

        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    getName(scanner);
                    break;
                case 2:
                    convertKmToMiles(scanner);
                    break;
                case 3:
                    convertCelsiusToFahrenheit(scanner);
                    break;
                case 4:
                    convertKgToPounds(scanner);
                    break;
                case 5:
                    convertMetersToFeet(scanner);
                    break;
                case 6:
                    convertLitersToGallons(scanner);
                    break;
                case 7:
                    convertSecondsToMinutes(scanner);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println();
            }
        }

        scanner.close();
    }

    static void showMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("1. Enter and display name");
        System.out.println("2. Convert Kilometers to Miles");
        System.out.println("3. Convert Celsius to Fahrenheit");
        System.out.println("4. Convert Kilograms to Pounds");
        System.out.println("5. Convert Meters to Feet");
        System.out.println("6. Convert Liters to Gallons");
        System.out.println("7. Convert Seconds to Minutes");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    static void getName(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);
    }

    static void convertKmToMiles(Scanner scanner) {
        System.out.print("Enter kilometers: ");
        double km = scanner.nextDouble();
        double miles = km * 0.621371;
        System.out.println(km + " km = " + String.format("%.2f", miles) + " miles");
    }

    static void convertCelsiusToFahrenheit(Scanner scanner) {
        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println(celsius + "°C = " + String.format("%.2f", fahrenheit) + "°F");
    }

    static void convertKgToPounds(Scanner scanner) {
        System.out.print("Enter weight in kilograms: ");
        double kg = scanner.nextDouble();
        double pounds = kg * 2.20462;
        System.out.println(kg + " kg = " + String.format("%.2f", pounds) + " pounds");
    }

    static void convertMetersToFeet(Scanner scanner) {
        System.out.print("Enter distance in meters: ");
        double meters = scanner.nextDouble();
        double feet = meters * 3.28084;
        System.out.println(meters + " m = " + String.format("%.2f", feet) + " feet");
    }

    static void convertLitersToGallons(Scanner scanner) {
        System.out.print("Enter volume in liters: ");
        double liters = scanner.nextDouble();
        double gallons = liters * 0.264172;
        System.out.println(liters + " L = " + String.format("%.2f", gallons) + " gallons");
    }

    static void convertSecondsToMinutes(Scanner scanner) {
        System.out.print("Enter time in seconds: ");
        int seconds = scanner.nextInt();
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;
        System.out.println(seconds + " seconds = " + minutes + " minutes and " + remainingSeconds + " seconds");
    }
}