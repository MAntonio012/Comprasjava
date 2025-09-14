import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Método para mostrar el menú
    static void mostrarMenu() {
        System.out.println("\n===== MENÚ DE COMPRA =====");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("Elige una opción: ");
    }

    // Método para leer opción del usuario
    static int leerOpcion(Scanner sc) {
        int opcion = -1;
        try {
            opcion = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Ingresa un número válido.");
        }
        return opcion;
    }

    // Método para agregar un producto al carrito
    static void agregarProducto(List<Double> carrito, double precio) {
        carrito.add(precio);
        System.out.println("✅ Producto agregado: $" + precio);
    }

    // Método para calcular el total con impuestos
    static double total(double base, double imp) {
        return base + (base * imp);
    }

    // Método para confirmar la compra
    static void confirmarCompra(String correo, double total) {
        System.out.println("\n===== REPORTE DE COMPRA =====");
        System.out.println("Correo de cliente: " + correo);
        System.out.println("Monto total pagado: $" + total);
        System.out.println("Gracias por su compra ");
    }

    // Método para pagar
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agrega productos antes de pagar.");
            return;
        }

        double subtotal = 0;
        for (double precio : carrito) {
            subtotal += precio;
        }

        double totalFinal = total(subtotal, 0.15); // 15% de IVA

        System.out.println("\nSubtotal: $" + subtotal);
        System.out.println("IVA (15%): $" + (subtotal * 0.15));
        System.out.println("Total a pagar: $" + totalFinal);

        // Validar correo electrónico
        System.out.print("\nIngresa tu correo electrónico para confirmar la compra: ");
        String correo = sc.nextLine();

        if (correo.contains("@") && correo.contains(".")) {
            confirmarCompra(correo, totalFinal);
            carrito.clear(); // Vaciar carrito después de la compra
        } else {
            System.out.println("Correo inválido. No se puede confirmar la compra.");
        }
    }

    // Método principal (orquestador)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el precio del producto: ");
                    try {
                        double precio = Double.parseDouble(sc.nextLine());
                        if (precio > 0) {
                            agregarProducto(carrito, precio);
                        } else {
                            System.out.println("El precio debe ser mayor que 0.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Ingrese un número válido.");
                    }
                    break;

                case 2:
                    pagar(carrito, sc);
                    break;

                case 3:
                    salir = true;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }

        sc.close();
    }
}