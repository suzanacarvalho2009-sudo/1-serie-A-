import java.util.Scanner;

public class ConvrsaoTemperatura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius, fahrenheit, kelvin;
          
        System.out.println("=== CONVERSOR DE TEMPERATURA ===");
        System.out.print("Digite a temperatura em Celsius (°C): ");
        celsius = input.nextDouble();


        fahrenheit = (celsius * 9 / 5) + 32;
        kelvin = celsius + 273.15;


        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f k\n", kelvin);

        input.close()
    }

}    