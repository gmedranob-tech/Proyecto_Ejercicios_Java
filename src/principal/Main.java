package principal;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== Bienvenido a mi Segundo Programa =====");
        System.out.println("             Gabriela Medrano\n");

        int opcion;

        do {
            System.out.println("===== MENÚ PRINCIPAL =====");
            System.out.println("1. Calculadora básica");
            System.out.println("2. Validación de Contraseña");
            System.out.println("3. Números Primos");
            System.out.println("4. Suma de Números Pares");
            System.out.println("5. Conversión de Temperatura");
            System.out.println("6. Contador de Vocales");
            System.out.println("7. Cálculo de Factorial");
            System.out.println("8. Juego de Adivinanza");
            System.out.println("9. Paso por Referencia");
            System.out.println("10. Tabla de Multiplicar");
            System.out.println("0. Salir\n");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1: calculadora(); break;
                case 2: validacionContrasena(); break;
                case 3: numerosPrimos(); break;
                case 4: sumaPares(); break;
                case 5: conversionTemperatura(); break;
                case 6: contadorDeVocales(); break;
                case 7: factorial(); break;
                case 8: juegoAdivinanza(); break;
                case 9: pasoPorReferencia(); break;
                case 10: tablaMultiplicar(); break;
                case 0:
                    System.out.println("\n=================================");
                    System.out.println("Gracias por usar mi programa.");
                    System.out.println("=================================");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    // ================= MÉTODOS DE VALIDACIÓN =================

    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número entero válido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número válido.");
            }
        }
    }

    public static void pausar() {
        System.out.println("\nPresione Enter para continuar...");
        sc.nextLine();
        System.out.println();
    }

    // ================= CALCULADORA =================

    public static void calculadora() {

        System.out.println("=== CALCULADORA BÁSICA ===");

        double num1 = leerDouble("Ingrese el Primer número: ");
        double num2 = leerDouble("Ingrese el Segundo número: ");

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");

        int opcion = leerEntero("Seleccione la operación: ");

        switch (opcion) {
            case 1: System.out.println("Resultado: " + (num1 + num2)); break;
            case 2: System.out.println("Resultado: " + (num1 - num2)); break;
            case 3: System.out.println("Resultado: " + (num1 * num2)); break;
            case 4:
                if (num2 != 0)
                    System.out.println("Resultado: " + (num1 / num2));
                else
                    System.out.println("Error: No se puede dividir entre cero.");
                break;
            default:
                System.out.println("Opción inválida.");
        }

        pausar();
    }

    // ================= VALIDACIÓN CONTRASEÑA =================

    public static void validacionContrasena() {

        String contrasena;

        do {
            System.out.println("=== VALIDACIÓN DE CONTRASEÑA ===");
            System.out.print("Ingrese la Contraseña: ");
            contrasena = sc.nextLine();

            if (!contrasena.equals("1234")) {
                System.out.println("Contraseña incorrecta.\n");
            }

        } while (!contrasena.equals("1234"));

        System.out.println("Acceso concedido.");
        pausar();
    }

    // ================= NÚMEROS PRIMOS =================

    public static boolean esPrimo(int numero) {

        if (numero <= 1) return false;

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) return false;
        }

        return true;
    }

    public static void numerosPrimos() {

        System.out.println("=== NÚMEROS PRIMOS ===");

        int numero = leerEntero("Ingrese un número: ");

        if (esPrimo(numero))
            System.out.println("El número es primo.");
        else
            System.out.println("El número NO es primo.");

        pausar();
    }

    // ================= SUMA DE PARES =================

    public static void sumaPares() {

        System.out.println("=== SUMA DE NÚMEROS PARES ===");

        int suma = 0;
        int numero = leerEntero("Ingrese un número (0 para salir): ");

        while (numero != 0) {

            if (numero % 2 == 0) {
                suma += numero;
            }

            numero = leerEntero("Ingrese un número (0 para salir): ");
        }

        System.out.println("La suma de los números pares es: " + suma);
        pausar();
    }

    // ================= CONVERSIÓN TEMPERATURA =================

    public static void conversionTemperatura() {

        System.out.println("=== CONVERSIÓN DE TEMPERATURA ===");
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEntero("Seleccione una opción: ");

        switch (opcion) {
            case 1: celsiusAFahrenheit(); break;
            case 2: fahrenheitACelsius(); break;
            default: System.out.println("Opción inválida.");
        }

        pausar();
    }

    public static void celsiusAFahrenheit() {
        double c = leerDouble("Ingrese grados Celsius: ");
        System.out.println("Equivale a: " + ((c * 9 / 5) + 32) + " °F");
    }

    public static void fahrenheitACelsius() {
        double f = leerDouble("Ingrese grados Fahrenheit: ");
        System.out.println("Equivale a: " + ((f - 32) * 5 / 9) + " °C");
    }

    // ================= CONTADOR VOCALES =================

    public static int contarVocales(String texto) {

        int contador = 0;
        texto = texto.toLowerCase();

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if ("aeiou".indexOf(letra) != -1)
                contador++;
        }

        return contador;
    }

    public static void contadorDeVocales() {

        System.out.println("=== CONTADOR DE VOCALES ===");
        System.out.print("Ingrese una palabra o frase: ");

        String texto = sc.nextLine();

        int total = contarVocales(texto);

        System.out.println("La cantidad de vocales es: " + total);
        pausar();
    }

    // ================= FACTORIAL =================

    public static long calcularFactorial(int numero) {

        long factorial = 1;

        for (int i = 1; i <= numero; i++)
            factorial *= i;

        return factorial;
    }

    public static void factorial() {

        System.out.println("=== CÁLCULO DE FACTORIAL ===");

        int numero = leerEntero("Ingrese un número entero: ");

        if (numero < 0)
            System.out.println("Error: El número no puede ser negativo.");
        else
            System.out.println("El factorial es: " + calcularFactorial(numero));

        pausar();
    }

    // ================= JUEGO =================

    public static void juegoAdivinanza() {

        System.out.println("=== JUEGO DE ADIVINANZA ===");

        int secreto = (int)(Math.random() * 100) + 1;
        int intento;

        do {
            intento = leerEntero("Adivine el número (1-100): ");

            if (intento < secreto)
                System.out.println("El número es mayor.");
            else if (intento > secreto)
                System.out.println("El número es menor.");
            else
                System.out.println("¡Felicidades! Adivinaste el número.");

        } while (intento != secreto);

        pausar();
    }

    // ================= PASO POR REFERENCIA =================

    static class Numeros {
        int a, b;
        Numeros(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }

    public static void intercambiar(Numeros n) {
        int temp = n.a;
        n.a = n.b;
        n.b = temp;
    }

    public static void pasoPorReferencia() {

        System.out.println("=== PASO POR REFERENCIA ===");

        int num1 = leerEntero("Ingrese el primer número: ");
        int num2 = leerEntero("Ingrese el segundo número: ");

        Numeros nums = new Numeros(num1, num2);

        System.out.println("Antes del intercambio:");
        System.out.println("Número 1: " + nums.a);
        System.out.println("Número 2: " + nums.b);

        intercambiar(nums);

        System.out.println("Después del intercambio:");
        System.out.println("Número 1: " + nums.a);
        System.out.println("Número 2: " + nums.b);

        pausar();
    }

    // ================= TABLA =================

    public static void generarTabla(int numero) {
        for (int i = 1; i <= 10; i++)
            System.out.println(numero + " x " + i + " = " + (numero * i));
    }

    public static void tablaMultiplicar() {

        System.out.println("=== TABLA DE MULTIPLICAR ===");

        int numero = leerEntero("Ingrese un número: ");
        generarTabla(numero);

        pausar();
    }
}