package AVALIAÇAO01;

public class ATIVIDADE02 {
    public static void main(String[] args) {
        System.out.println("E essa é a Atividade02");
        System.out.println("Coversao de Temperatura");

        //Informe auma temperatura em graus Celcius;
        System.out.println("____________________________________________________");

        double celcius = 25;

        double fahrenheit = (celcius * 9 /5) + 32;
        double kelvin = (celcius + 273.15);
        System.out.println("Tempertaura em Celcius: " + celcius + " °C");
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Temperatura em Kelvin: " + kelvin + " K");
    }
}

