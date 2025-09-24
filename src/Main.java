import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Zapato> zapatos = new ArrayList<>();

        zapatos.add(new Elegante("Massimo Dutti", "Bambini", 44, 89.99));
        zapatos.add(new Elegante("Christian Dior", "Breeze", 40, 299.99));
        zapatos.add(new Casual("Nike", "Air Force 1", 39, 59.99));
        zapatos.add(new Casual("Converse", "Basic 1", 41, 45.99));
        zapatos.add(new Deportivo("Mizuno", "Trackrailer", 44, 79.99));
        zapatos.add(new Deportivo("Asics", "GEL 1", 37, 59.99));

        // MOSTRAR INVENTARIO
        zapatos.forEach(System.out::println);

        Scanner sc = new Scanner(System.in);
        System.out.println("\nQue tipo de zapatos quieres comprar?\n1-ELEGANTES\n2-CASUAL\n3-DEPORTIVOS");
        int respuestaTipo = sc.nextInt();
        sc.nextLine(); // LIMPIA SALTA DE LINEA PENDIENTE POR ENTER DE USUARIO

        // 1) MAPEAR OPCION
        Categoria cat = categoriaDesdeOpcion(respuestaTipo);
        if (cat == null) {
            System.out.println("Opción inválida. Fin del programa.");
            return;
        }

        // 2) FILTRAR INVENTARIO
        List<Zapato> catalogo = filtrarPorCategoria(zapatos, cat);
        if (catalogo.isEmpty()) {
            System.out.println("No hay zapatos de esa categoría.");
            return;
        }
        // 3) MOSTRAR MODELOS
        System.out.println("\nModelos disponibles:");
        mostrarModelos(catalogo);

        // 4) BUCLE COMPRA POR MODELO
        double gastoTotal = 0.0;
        while (true) {
            System.out.print("\nEscribe el NOMBRE del modelo a comprar (o 'salir'): ");
            String modelo = sc.nextLine().trim();
            if (modelo.equalsIgnoreCase("salir")) break;

            Zapato elegido = buscarPorModelo(catalogo, modelo);
            if (elegido == null) {
                System.out.println("Modelo no encontrado. Disponibles:");
                mostrarModelos(catalogo);
                continue; // vuelve a pedir modelo
            }

            gastoTotal += elegido.getPrecio();
            System.out.printf("Añadido: %s — %.2f€ | Gasto total: %.2f€%n",
                    elegido.getModelo(), elegido.getPrecio(), gastoTotal);
        }

// ==== PASO 4: Despedida ====
        System.out.printf("%nGasto total: %.2f€%n¡Hasta la próxima!%n", gastoTotal);

    }

    // 1) MAPEAR OPCION (HELPER)
    static Categoria categoriaDesdeOpcion(int opcion) {
        return switch (opcion) {
            case 1 -> Categoria.ELEGANTE;
            case 2 -> Categoria.CASUAL;
            case 3 -> Categoria.DEPORTIVO;
            default -> null;
        };
    }

    // 2) FILTRAR OPCION (HELPER)
    static List<Zapato> filtrarPorCategoria(List<Zapato> inv, Categoria cat) {
        List<Zapato> res = new ArrayList<>();
        for (Zapato z : inv) {
            if (z.getCategoria() == cat) {
                res.add(z);
            }
        }
        return res;
    }

    // 3) MOSTRAR MODELOS (HELPER)
    static void mostrarModelos(List<Zapato> lista) {
        for (Zapato z : lista) {
            System.out.printf("- %s (%.2f€)%n", z.getModelo(), z.getPrecio());
        }
    }

    // 4) BUCLE COMPRA POR MODELO (HELPER)
    static Zapato buscarPorModelo(List<Zapato> lista, String modelo) {
        for (Zapato z : lista) {
            if (z.getModelo().equalsIgnoreCase(modelo)) return z;
        }
        return null;
    }
}
