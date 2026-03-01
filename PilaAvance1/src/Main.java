import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pila pila = new Pila();
        int opcion;

        do {
            menu();
            opcion = leerOpcion(scanner);

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la rutina: ");
                    String nombre = scanner.nextLine().trim();
                    System.out.print("Tipo de retorno: ");
                    String tipo = scanner.nextLine().trim();
                    if (!nombre.isEmpty() && !tipo.isEmpty()) {
                        pila.push(nombre, tipo);
                    } else {
                        System.out.println("El nombre y el tipo no pueden estar vacios");
                    }
                    break;

                case 2:
                    pila.pop();
                    break;

                case 3:
                    Nodo cima = pila.peek();
                    if (cima != null) {
                        System.out.println("Rutina activa: " + cima);
                    }
                    break;

                case 4:
                    pila.mostrar();
                    break;

                case 5:
                    System.out.println("Llamadas activas: " + pila.tamanio());
                    break;

                case 6:
                    pila.vaciar();
                    break;

                case 7:
                    demo(pila);
                    break;

                case 0:
                    System.out.println("Hasta luego");
                    break;

                default:
                    System.out.println("Opcion no valida");
            }

            System.out.println();

        } while (opcion != 0);

        scanner.close();
    }

    //Muestra las opciones del menu
    private static void menu() {
        System.out.println("=== Gestion de llamadas a rutinas ===");
        System.out.println("1. Apilar rutina (push)");
        System.out.println("2. Retornar de rutina (pop)");
        System.out.println("3. Ver rutina activa (peek)");
        System.out.println("4. Mostrar stack trace");
        System.out.println("5. Ver cantidad de llamadas activas");
        System.out.println("6. Vaciar pila");
        System.out.println("7. Ejecutar demostracion");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    //Lee una opcion numerica del usuario
    private static int leerOpcion(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    //Simula un ciclo de llamadas anidadas y sus retornos
    private static void demo(Pila pila) {
        System.out.println("--- Inicio de demostracion ---");

        pila.push("main", "void");
        pila.push("leerDatos", "String[]");
        pila.push("validarEntrada", "boolean");
        pila.push("calcularImpuesto", "double");

        System.out.println();
        pila.mostrar();

        System.out.println("\nRetornando de las rutinas...");
        pila.pop();
        pila.pop();
        pila.pop();
        pila.pop();

        System.out.println("\nEstado final:");
        pila.mostrar();

        System.out.println("--- Fin de demostracion ---");
    }
}