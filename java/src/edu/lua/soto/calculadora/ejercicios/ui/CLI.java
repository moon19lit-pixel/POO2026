package edu.lua.soto.calculadora.ejercicios.ui;
import edu.lua.soto.calculadora.ejercicios.process.Calculadora;
import edu.lua.soto.calculadora.ejercicios.process.Operacion;
import java.util.Scanner;
import java.util.Scanner;

public class CLI {


    private static Calculadora calculadora = new Calculadora();

    public static void start() {

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {

            mostrarMenu();
            System.out.print("Selecciona una opción: ");
            int opcion = scanner.nextInt();

            // Opción para salir
            if (opcion == 9) {
                continuar = false;
                System.out.println("Saliendo del programa");
                break;
            }

            try {

                calculadora.setOperacion(opcion);

                ejecutarOperacion(scanner);

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Fin del programa");
    }


    private static void ejecutarOperacion(Scanner scanner) {

        System.out.print("Introduce el primer número: ");
        int numero1 = scanner.nextInt();

        System.out.print("Introduce el segundo número: ");
        int numero2 = scanner.nextInt();

        // Se ejecuta la operación seleccionada
        int resultado = calculadora.operacion.apply(numero1, numero2);

        System.out.println("El resultado es: " + resultado);
        System.out.println();
    }

    //menú de opciones
    private static void mostrarMenu() {

        System.out.println("MENÚ DE OPERACIONES");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. Potencia");
        System.out.println("5. División");
        System.out.println("6. Raíz");
        System.out.println("7. Logaritmo");
        System.out.println("8. Módulo");
        System.out.println("9. Salir");
    }
}

