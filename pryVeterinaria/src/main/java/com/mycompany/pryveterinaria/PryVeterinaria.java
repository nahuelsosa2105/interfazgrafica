package com.mycompany.pryveterinaria;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import com.veterinaria.Cliente;
import com.veterinaria.Veterinario;
import com.veterinaria.Producto;
import com.veterinaria.Venta;
import com.veterinaria.Cita;
import com.veterinaria.Especialidad;
import com.veterinaria.builder.ClienteBuilder;
import com.veterinaria.builder.VeterinarioBuilder;
import com.veterinaria.builder.ProductoBuilder;
import com.veterinaria.singleton.ScannerSingleton;
import com.veterinaria.observer.GestorNotificaciones;
import com.veterinaria.observer.NotificadorStock;
import com.veterinaria.observer.NotificadorCitas;
import com.veterinaria.strategy.EstrategiaDescuento;
import com.veterinaria.strategy.SinDescuento;
import com.veterinaria.strategy.DescuentoPorCantidad;
import com.veterinaria.strategy.DescuentoPorVolumen;
import com.veterinaria.negocio.AbmServicioCliente;
import com.veterinaria.negocio.AbmServicioVeterinario;
import com.veterinaria.negocio.AbmServicioProducto;
import com.veterinaria.negocio.AbmServicioVenta;
import com.veterinaria.negocio.AbmServicioCita;
import java.sql.SQLException;

public class PryVeterinaria {

    private static final ScannerSingleton scannerSingleton = ScannerSingleton.getInstancia();
    private static final GestorNotificaciones gestorNotificaciones = GestorNotificaciones.getInstancia();
    private static final AbmServicioCliente servicioCliente = new AbmServicioCliente();
    private static final AbmServicioVeterinario servicioVeterinario = new AbmServicioVeterinario();
    private static final AbmServicioProducto servicioProducto = new AbmServicioProducto();
    private static final AbmServicioVenta servicioVenta = new AbmServicioVenta();
    private static final AbmServicioCita servicioCita = new AbmServicioCita();

    public static void main(String[] args) {
        try {
            inicializarObservers();
            menuPrincipal();
        } catch (SQLException e) {
            System.err.println("Error de conexión a la base de datos: " + e.getMessage());
            System.err.println("Asegúrese de que XAMPP esté ejecutándose y MySQL esté activo.");
        } finally {
            scannerSingleton.cerrar();
        }
    }

    private static void inicializarObservers() {
        gestorNotificaciones.agregarObserver(new NotificadorStock());
        gestorNotificaciones.agregarObserver(new NotificadorCitas());
    }

    // ------------------- Menú principal -------------------
    private static void menuPrincipal() {
        int opcion;
        do {
            cabeceraMenu();
            opcion = leerEntero("Opcion: ");
            switch (opcion) {
                case 1 -> altaCliente();
                case 2 -> altaVeterinario();
                case 3 -> altaProducto();
                case 4 -> registrarVenta();
                case 5 -> registrarCita();
                case 6 -> listarClientes();
                case 7 -> listarVeterinarios();
                case 8 -> listarProductos();
                case 9 -> listarCitas();
                case 10 -> menuReportes();
                case 11 -> System.out.println("Gracias por usar la veterinaria!");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 11);
    }

    private static void cabeceraMenu() {
        System.out.println("\n========= MENU VETERINARIA =========");
        System.out.println("1. Agregar Cliente");
        System.out.println("2. Agregar Veterinario");
        System.out.println("3. Agregar Producto");
        System.out.println("4. Registrar Venta");
        System.out.println("5. Registrar Cita/Turno");
        System.out.println("6. Listar Clientes");
        System.out.println("7. Listar Veterinarios");
        System.out.println("8. Listar Productos");
        System.out.println("9. Listar Citas");
        System.out.println("10. Reportes");
        System.out.println("11. Salir");
        System.out.println("===================================");
    }

    // ------------------- Altas -------------------
    private static void altaCliente() {
        try {
            System.out.println("\n=== Alta de Cliente ===");
            System.out.print("Nombre: ");
            String nombre = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Apellido: ");
            String apellido = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("DNI: ");
            String dni = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Telefono: ");
            String telefono = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Direccion: ");
            String direccion = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Correo: ");
            String correo = scannerSingleton.getScanner().nextLine().trim();

            Cliente cliente = new ClienteBuilder()
                    .nombre(nombre)
                    .apellido(apellido)
                    .dni(dni)
                    .telefono(telefono)
                    .direccion(direccion)
                    .correo(correo)
                    .build();
            servicioCliente.cargarCliente(cliente);
            System.out.println("Cliente agregado correctamente!");
        } catch (SQLException e) {
            System.err.println("Error al guardar cliente: " + e.getMessage());
        }
    }

    private static void altaVeterinario() {
        try {
            System.out.println("\n=== Alta de Veterinario ===");
            System.out.print("Matricula: ");
            String matricula = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Nombre: ");
            String nombre = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Apellido: ");
            String apellido = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("DNI: ");
            String dni = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Telefono: ");
            String telefono = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Direccion: ");
            String direccion = scannerSingleton.getScanner().nextLine().trim();

            Veterinario veterinario = new VeterinarioBuilder()
                    .matricula(matricula)
                    .nombre(nombre)
                    .apellido(apellido)
                    .dni(dni)
                    .telefono(telefono)
                    .direccion(direccion)
                    .build();
            servicioVeterinario.cargarVeterinario(veterinario);
            System.out.println("Veterinario agregado correctamente!");
        } catch (SQLException e) {
            System.err.println("Error al guardar veterinario: " + e.getMessage());
        }
    }

    private static void altaProducto() {
        try {
            System.out.println("\n=== Alta de Producto ===");
            System.out.print("Codigo: ");
            String codigo = scannerSingleton.getScanner().nextLine().trim();
            System.out.print("Nombre: ");
            String nombre = scannerSingleton.getScanner().nextLine().trim();
            double precio = leerDouble("Precio: ");
            int stock = leerEntero("Stock inicial: ");

            if (servicioProducto.buscarPorCodigo(codigo) != null) {
                System.out.println("Ya existe un producto con ese código.");
                return;
            }
            Producto producto = new ProductoBuilder()
                    .codigo(codigo)
                    .nombre(nombre)
                    .precio(precio)
                    .stock(stock)
                    .build();
            servicioProducto.cargarProducto(producto);
            System.out.println("Producto agregado correctamente!");
        } catch (SQLException e) {
            System.err.println("Error al guardar producto: " + e.getMessage());
        }
    }

    // ------------------- Ventas -------------------
    private static void registrarVenta() {
        try {
            List<Producto> productos = servicioProducto.listarTodos();
            if (productos.isEmpty()) {
                System.out.println("No hay productos cargados.");
                return;
            }
            System.out.println("\n=== Registrar Venta ===");
            listarProductos();
            System.out.print("Codigo de producto: ");
            String cod = scannerSingleton.getScanner().nextLine().trim();
            Producto p = servicioProducto.buscarPorCodigo(cod);
            if (p == null) {
                System.out.println("Producto no encontrado.");
                return;
            }
            int cant = leerEntero("Cantidad: ");
            if (cant <= 0) {
                System.out.println("Cantidad invalida.");
                return;
            }
            if (cant > p.getStock()) {
                System.out.println("Stock insuficiente. Stock actual: " + p.getStock());
                return;
            }

            System.out.println("Estrategia de descuento:");
            System.out.println("1. Sin descuento");
            System.out.println("2. Descuento por cantidad (5+ unidades: 10% descuento)");
            System.out.println("3. Descuento por volumen (10+ unidades: 15% descuento)");
            int opcionDescuento = leerEntero("Seleccione opcion: ");
            EstrategiaDescuento estrategia = obtenerEstrategiaDescuento(opcionDescuento);

            double precioFinal = estrategia.calcularPrecioFinal(p.getPrecio(), cant);
            p.setStock(p.getStock() - cant);
            servicioProducto.modificarProducto(p);
            Venta venta = new Venta(p, cant, LocalDate.now(), precioFinal);
            servicioVenta.cargarVenta(venta);
            System.out.println("Venta registrada. Precio final: $" + 
                             String.format(java.util.Locale.US, "%.2f", precioFinal) + 
                             ". Nuevo stock de " + p.getNombre() + ": " + p.getStock());
            
            gestorNotificaciones.notificarObservers("VENTA_REGISTRADA", p);
        } catch (SQLException e) {
            System.err.println("Error al registrar venta: " + e.getMessage());
        }
    }

    private static EstrategiaDescuento obtenerEstrategiaDescuento(int opcion) {
        return switch (opcion) {
            case 2 -> new DescuentoPorCantidad();
            case 3 -> new DescuentoPorVolumen();
            default -> new SinDescuento();
        };
    }

    // ------------------- Citas -------------------
    private static void registrarCita() {
        try {
            List<Cliente> clientes = servicioCliente.listarTodos();
            List<Veterinario> veterinarios = servicioVeterinario.listarTodos();
            if (clientes.isEmpty() || veterinarios.isEmpty()) {
                System.out.println("Debe haber al menos 1 cliente y 1 veterinario cargados.");
                return;
            }

            System.out.println("\n=== Registrar Cita / Turno ===");
            listarClientes();
            int idxCliente = leerEntero("Seleccione Nº de cliente: ") - 1;
            if (!idxValido(idxCliente, clientes.size())) {
                System.out.println("Cliente invalido.");
                return;
            }

            listarVeterinarios();
            int idxVet = leerEntero("Seleccione Nº de veterinario: ") - 1;
            if (!idxValido(idxVet, veterinarios.size())) {
                System.out.println("Veterinario invalido.");
                return;
            }

            System.out.println("Especialidades disponibles:");
            Especialidad[] esp = Especialidad.values();
            for (int i = 0; i < esp.length; i++) {
                System.out.println((i + 1) + ". " + esp[i]);
            }
            int idxEsp = leerEntero("Elija especialidad: ") - 1;
            if (!idxValido(idxEsp, esp.length)) {
                System.out.println("Especialidad invalida.");
                return;
            }

            System.out.print("Fecha (YYYY-MM-DD, Enter = hoy): ");
            String fechaStr = scannerSingleton.getScanner().nextLine().trim();
            LocalDate fecha;
            if (fechaStr.isEmpty()) {
                fecha = LocalDate.now();
            } else {
                try {
                    fecha = LocalDate.parse(fechaStr);
                } catch (Exception e) {
                    System.out.println("Fecha invalida. Se usara la fecha de hoy.");
                    fecha = LocalDate.now();
                }
            }

            System.out.print("Motivo: ");
            String motivo = scannerSingleton.getScanner().nextLine().trim();

            Cliente clienteSeleccionado = clientes.get(idxCliente);
            Veterinario veterinarioSeleccionado = veterinarios.get(idxVet);
            
            if (clienteSeleccionado.getId() == null) {
                System.out.println("Error: El cliente seleccionado no tiene ID asignado.");
                return;
            }
            if (veterinarioSeleccionado.getId() == null) {
                System.out.println("Error: El veterinario seleccionado no tiene ID asignado.");
                return;
            }
            
            Cita c = new Cita(fecha, esp[idxEsp], clienteSeleccionado, veterinarioSeleccionado, motivo);
            servicioCita.cargarCita(c);
            System.out.println("Cita registrada: " + c);
            
            gestorNotificaciones.notificarObservers("CITA_REGISTRADA", c);
        } catch (SQLException e) {
            System.err.println("Error al registrar cita: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ------------------- Listados -------------------
    private static void listarClientes() {
        try {
            List<Cliente> clientes = servicioCliente.listarTodos();
            System.out.println("\n=== Lista de Clientes ===");
            if (clientes.isEmpty()) {
                System.out.println("No hay clientes registrados.");
                return;
            }
            for (int i = 0; i < clientes.size(); i++) {
                System.out.println((i + 1) + ") " + clientes.get(i));
            }
        } catch (Exception e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
        }
    }

    private static void listarVeterinarios() {
        try {
            List<Veterinario> veterinarios = servicioVeterinario.listarTodos();
            System.out.println("\n=== Lista de Veterinarios ===");
            if (veterinarios.isEmpty()) {
                System.out.println("No hay veterinarios registrados.");
                return;
            }
            for (int i = 0; i < veterinarios.size(); i++) {
                System.out.println((i + 1) + ") " + veterinarios.get(i));
            }
        } catch (Exception e) {
            System.err.println("Error al listar veterinarios: " + e.getMessage());
        }
    }

    private static void listarProductos() {
        try {
            List<Producto> productos = servicioProducto.listarTodos();
            System.out.println("\n=== Lista de Productos ===");
            if (productos.isEmpty()) {
                System.out.println("No hay productos registrados.");
                return;
            }
            for (Producto p : productos) {
                System.out.println(p);
            }
        } catch (Exception e) {
            System.err.println("Error al listar productos: " + e.getMessage());
        }
    }

    private static void listarCitas() {
        try {
            List<Cita> citas = servicioCita.listarTodas();
            System.out.println("\n=== Lista de Citas ===");
            if (citas.isEmpty()) {
                System.out.println("No hay citas registradas.");
                return;
            }
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ") " + citas.get(i));
            }
        } catch (Exception e) {
            System.err.println("Error al listar citas: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ------------------- Reportes -------------------
    private static void menuReportes() {
        int op;
        do {
            System.out.println("\n=== Reportes ===");
            System.out.println("1. Stock (minimo, maximo, promedio)");
            System.out.println("2. Turnos por especialidad (mas y menos frecuentes)");
            System.out.println("3. Ventas (producto mas vendido y menos vendido)");
            System.out.println("4. Volver");
            op = leerEntero("Opcion: ");
            switch (op) {
                case 1 -> reporteStock();
                case 2 -> reporteTurnosPorEspecialidad();
                case 3 -> reporteVentas();
                case 4 -> {}
                default -> System.out.println("Opcion invalida.");
            }
        } while (op != 4);
    }

    private static void reporteStock() {
        try {
            List<Producto> productos = servicioProducto.listarTodos();
            System.out.println("\n--- Reporte de Stock ---");
            if (productos.isEmpty()) {
                System.out.println("No hay productos.");
                return;
            }
            Producto min = productos.stream()
                    .min(Comparator.comparingInt(Producto::getStock)).orElse(null);
            Producto max = productos.stream()
                    .max(Comparator.comparingInt(Producto::getStock)).orElse(null);
            double promedio = productos.stream()
                    .mapToInt(Producto::getStock).average().orElse(0);

            System.out.println("Stock minimo : " + min.getStock() + " (" + min.getNombre() + ")");
            System.out.println("Stock maximo : " + max.getStock() + " (" + max.getNombre() + ")");
            System.out.printf(java.util.Locale.US, "Stock promedio: %.2f unidades%n", promedio);
        } catch (Exception e) {
            System.err.println("Error al generar reporte de stock: " + e.getMessage());
        }
    }

    private static void reporteTurnosPorEspecialidad() {
        try {
            List<Cita> citas = servicioCita.listarTodas();
            System.out.println("\n--- Turnos por Especialidad ---");
            if (citas.isEmpty()) {
                System.out.println("No hay citas registradas.");
                return;
            }
            Map<Especialidad, Long> conteo = citas.stream()
                    .collect(Collectors.groupingBy(Cita::getEspecialidad, Collectors.counting()));

            long max = conteo.values().stream().mapToLong(Long::longValue).max().orElse(0);
            long min = conteo.values().stream().mapToLong(Long::longValue).min().orElse(0);

            List<Especialidad> masFrecuentes = conteo.entrySet().stream()
                    .filter(e -> e.getValue() == max)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            List<Especialidad> menosFrecuentes = conteo.entrySet().stream()
                    .filter(e -> e.getValue() == min)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());

            System.out.println("Totales por especialidad: " + conteo);
            System.out.println("Mas frecuente : " + masFrecuentes + " (" + max + " turnos)");
            System.out.println("Menos frecuente: " + menosFrecuentes + " (" + min + " turnos)");
        } catch (Exception e) {
            System.err.println("Error al generar reporte de turnos: " + e.getMessage());
        }
    }

    private static void reporteVentas() {
        try {
            List<Venta> ventas = servicioVenta.listarTodas();
            System.out.println("\n--- Ventas: productos mas/menos vendidos ---");
            if (ventas.isEmpty()) {
                System.out.println("No hay ventas registradas.");
                return;
            }
            Map<String, Integer> cantidadesPorProducto = new HashMap<>();
            for (Venta v : ventas) {
                String codigo = v.getProducto().getCodigo();
                cantidadesPorProducto.merge(codigo, v.getCantidad(), Integer::sum);
            }
            int max = cantidadesPorProducto.values().stream().mapToInt(i -> i).max().orElse(0);
            int min = cantidadesPorProducto.values().stream().mapToInt(i -> i).min().orElse(0);

            List<Producto> masVendidos = cantidadesPorProducto.entrySet().stream()
                    .filter(e -> e.getValue() == max)
                    .map(e -> servicioProducto.buscarPorCodigo(e.getKey()))
                    .filter(p -> p != null)
                    .collect(Collectors.toList());

            List<Producto> menosVendidos = cantidadesPorProducto.entrySet().stream()
                    .filter(e -> e.getValue() == min)
                    .map(e -> servicioProducto.buscarPorCodigo(e.getKey()))
                    .filter(p -> p != null)
                    .collect(Collectors.toList());

            System.out.println("Acumulado por producto (cod->cant): " + cantidadesPorProducto);
            System.out.println("Mas vendido   : " + formatListaProductos(masVendidos) + " (" + max + " uds)");
            System.out.println("Menos vendido : " + formatListaProductos(menosVendidos) + " (" + min + " uds)");
        } catch (Exception e) {
            System.err.println("Error al generar reporte de ventas: " + e.getMessage());
        }
    }

    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scannerSingleton.getScanner().nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scannerSingleton.getScanner().nextLine().trim();
            try {
                return Double.parseDouble(s.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero valido.");
            }
        }
    }

    private static boolean idxValido(int idx, int size) {
        return idx >= 0 && idx < size;
    }

    private static String formatListaProductos(List<Producto> lista) {
        return lista.stream()
                .map(p -> p.getNombre() + " [" + p.getCodigo() + "]")
                .collect(Collectors.joining(", "));
    }
}
