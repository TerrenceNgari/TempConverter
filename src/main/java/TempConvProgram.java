import java.util.Scanner;

public class TempConvProgram {

  private static final int EXIT_OPTION = 4;
  private static final double ABSOLUTE_ZERO_CELSIUS = -273.15;
  private static final double ABSOLUTE_ZERO_FAHRENHEIT = -459.67;

  public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
      int choice;

      do {
        displayMenu();
        choice = readChoice(scanner);

        switch (choice) {
          case 1 -> performConversion(scanner, 1);
          case 2 -> performConversion(scanner, 2);
          case 3 -> performConversion(scanner, 3);
          case EXIT_OPTION -> System.out.println("Goodbye!");
          default -> System.out.println(
                  "Invalid choice. Please select 1 to 4.");
        }

      } while (choice != EXIT_OPTION);
    }
  }

  private static void displayMenu() {
    System.out.println("\n=== Temperature Converter ===");
    System.out.println("1. Celsius to Fahrenheit");
    System.out.println("2. Fahrenheit to Celsius");
    System.out.println("3. Celsius to Kelvin");
    System.out.println("4. Exit");
    System.out.print("Enter your choice: ");
  }

  private static int readChoice(Scanner scanner) {
    while (!scanner.hasNextInt()) {
      System.out.print("Invalid input. Enter an integer: ");
      scanner.next();
    }

    return scanner.nextInt();
  }

  private static double readTemperature(Scanner scanner) {
    while (true) {
      System.out.print("Enter temperature: ");

      if (scanner.hasNextDouble()) {
        double temperature = scanner.nextDouble();

        if (Double.isFinite(temperature)) {
          return temperature;
        }
      } else {
        scanner.next();
      }

      System.out.println("Invalid temperature. Try again.");
    }
  }

  private static void performConversion(
          Scanner scanner, int choice) {

    double temperature = readTemperature(scanner);

    double minimumTemperature = choice == 2
            ? ABSOLUTE_ZERO_FAHRENHEIT
            : ABSOLUTE_ZERO_CELSIUS;

    if (temperature < minimumTemperature) {
      System.out.println(
              "Invalid temperature: below absolute zero.");
      return;
    }

    double result;
    String unit;

    switch (choice) {
      case 1 -> {
        result = TemperatureConverter
                .convertCelsiusToFahrenheit(temperature);
        unit = "°F";
      }
      case 2 -> {
        result = TemperatureConverter
                .convertFahrenheitToCelsius(temperature);
        unit = "°C";
      }
      case 3 -> {
        result = TemperatureConverter
                .convertCelsiusToKelvin(temperature);
        unit = "K";
      }
      default -> {
        return;
      }
    }

    System.out.printf("Result: %.2f %s%n", result, unit);
  }
}