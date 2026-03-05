package co.sena.tiendabicicletas;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class SistemaTienda {

    private static final ArrayList<Bicicleta> bicicletas = new ArrayList<>();
    private static final ArrayList<Cliente>   clientes   = new ArrayList<>();
    private static final ArrayList<Venta>     ventas     = new ArrayList<>();

    private static final String ARCHIVO_BICICLETAS = "bicicletas.csv";
    private static final String ARCHIVO_CLIENTES   = "clientes.csv";
    private static final String ARCHIVO_VENTAS     = "ventas.csv";

    // ===================================================================
    //  MAIN
    // ===================================================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println("   TIENDA DE BICICLETAS  –  Menú Principal");
            System.out.println("========================================");
            System.out.println(" 1. Gestión de Bicicletas");
            System.out.println(" 2. Gestión de Clientes");
            System.out.println(" 3. Ventas");
            System.out.println("----------------------------------------");
            System.out.println("10. Reporte del día (hoy)");
            System.out.println("11. Reporte por fecha (YYYY-MM-DD)");
            System.out.println("12. Reporte por tipo de bicicleta");
            System.out.println("13. Top bicicleta más vendida");
            System.out.println("14. Top cliente (más compra en $)");
            System.out.println("----------------------------------------");
            System.out.println("15. Guardar datos (archivo)");
            System.out.println("16. Cargar datos (archivo)");
            System.out.println("----------------------------------------");
            System.out.println(" 0. Salir");
            System.out.print("Elige una opción: ");
            System.out.flush();

            opcion = leerEntero(sc);

            switch (opcion) {
                case  1 -> menuBicicletas(sc);
                case  2 -> menuClientes(sc);
                case  3 -> menuVentas(sc);
                case 10 -> reporteHoy();
                case 11 -> reportePorFecha(sc);
                case 12 -> reportePorTipo();
                case 13 -> topBicicletaMasVendida();
                case 14 -> topClienteMayorCompra();
                case 15 -> guardarDatos();
                case 16 -> cargarDatos();
                case  0 -> System.out.println("Saliendo... ✔");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    // ===================================================================
    //  MENÚS DE GESTIÓN
    // ===================================================================

    private static void menuBicicletas(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Gestión de Bicicletas ---");
            System.out.println("1. Registrar bicicleta");
            System.out.println("2. Listar bicicletas");
            System.out.println("3. Buscar por código");
            System.out.println("4. Actualizar inventario");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            System.out.flush();
            op = leerEntero(sc);
            switch (op) {
                case 1 -> registrarBicicleta(sc);
                case 2 -> listarBicicletas();
                case 3 -> buscarBicicleta(sc);
                case 4 -> actualizarInventario(sc);
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static void menuClientes(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Gestión de Clientes ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar por documento");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            System.out.flush();
            op = leerEntero(sc);
            switch (op) {
                case 1 -> registrarCliente(sc);
                case 2 -> listarClientes();
                case 3 -> buscarCliente(sc);
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static void menuVentas(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- Ventas ---");
            System.out.println("1. Registrar venta");
            System.out.println("2. Listar ventas");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            System.out.flush();
            op = leerEntero(sc);
            switch (op) {
                case 1 -> registrarVenta(sc);
                case 2 -> listarVentas();
                case 0 -> {}
                default -> System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    // ===================================================================
    //  BICICLETAS
    // ===================================================================

    private static void registrarBicicleta(Scanner sc) {
        System.out.print("Código (único): ");
        System.out.flush();
        String codigo = sc.nextLine().trim();
        if (codigo.isEmpty()) { System.out.println("El código no puede estar vacío."); return; }
        if (encontrarBicicletaPorCodigo(codigo) != null) { System.out.println("Ya existe esa bicicleta."); return; }

        System.out.print("Marca: ");    System.out.flush(); String marca  = sc.nextLine().trim();
        System.out.print("Modelo: ");   System.out.flush(); String modelo = sc.nextLine().trim();

        System.out.println("Tipo de bicicleta:");
        System.out.println("  1. Montaña");
        System.out.println("  2. Ruta");
        System.out.println("  3. Urbana");
        System.out.print("Elige (1-3): "); System.out.flush();
        String tipo = switch (leerEntero(sc)) {
            case 1 -> "Montaña";
            case 2 -> "Ruta";
            case 3 -> "Urbana";
            default -> null;
        };
        if (tipo == null) { System.out.println("Tipo inválido."); return; }

        System.out.print("Precio: ");   System.out.flush();
        double precio = leerDouble(sc);
        if (precio <= 0) { System.out.println("El precio debe ser mayor que 0."); return; }

        System.out.print("Inventario inicial: "); System.out.flush();
        int inv = leerEntero(sc);
        if (inv < 0) { System.out.println("El inventario no puede ser negativo."); return; }

        bicicletas.add(new Bicicleta(codigo, marca, modelo, tipo, precio, inv));
        System.out.println("Bicicleta registrada. ✔");
    }

    private static void listarBicicletas() {
        if (bicicletas.isEmpty()) { System.out.println("No hay bicicletas registradas."); return; }
        System.out.println("\nListado de bicicletas:");
        bicicletas.forEach(b -> System.out.println("  - " + b));
    }

    private static void buscarBicicleta(Scanner sc) {
        System.out.print("Código: "); System.out.flush();
        String codigo = sc.nextLine().trim();
        Bicicleta b = encontrarBicicletaPorCodigo(codigo);
        System.out.println(b == null ? "No existe." : "Encontrada: " + b);
    }

    private static void actualizarInventario(Scanner sc) {
        System.out.print("Código bicicleta: "); System.out.flush();
        String codigo = sc.nextLine().trim();
        Bicicleta b = encontrarBicicletaPorCodigo(codigo);
        if (b == null) { System.out.println("No existe."); return; }
        System.out.println("Inventario actual: " + b.getInventario());
        System.out.print("Nuevo inventario: "); System.out.flush();
        int nuevo = leerEntero(sc);
        if (nuevo < 0) { System.out.println("No puede ser negativo."); return; }
        b.setInventario(nuevo);
        System.out.println("Inventario actualizado. ✔");
    }

    // ===================================================================
    //  CLIENTES
    // ===================================================================

    private static void registrarCliente(Scanner sc) {
        System.out.print("Documento (único): "); System.out.flush();
        String doc = sc.nextLine().trim();
        if (doc.isEmpty()) { System.out.println("El documento no puede estar vacío."); return; }
        if (encontrarClientePorDocumento(doc) != null) { System.out.println("Ya existe ese cliente."); return; }

        System.out.print("Nombre: ");   System.out.flush(); String nombre = sc.nextLine().trim();
        System.out.print("Teléfono: "); System.out.flush(); String tel    = sc.nextLine().trim();
        if (nombre.isEmpty() || tel.isEmpty()) { System.out.println("Nombre y teléfono son obligatorios."); return; }

        clientes.add(new Cliente(doc, nombre, tel));
        System.out.println("Cliente registrado. ✔");
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) { System.out.println("No hay clientes registrados."); return; }
        System.out.println("\nListado de clientes:");
        clientes.forEach(c -> System.out.println("  - " + c));
    }

    private static void buscarCliente(Scanner sc) {
        System.out.print("Documento: "); System.out.flush();
        String doc = sc.nextLine().trim();
        Cliente c = encontrarClientePorDocumento(doc);
        System.out.println(c == null ? "No existe." : "Encontrado: " + c);
    }

    // ===================================================================
    //  VENTAS
    // ===================================================================

    private static void registrarVenta(Scanner sc) {
        if (clientes.isEmpty())   { System.out.println("Registra un cliente primero."); return; }
        if (bicicletas.isEmpty()) { System.out.println("Registra una bicicleta primero."); return; }

        System.out.print("Documento del cliente: "); System.out.flush();
        Cliente cliente = encontrarClientePorDocumento(sc.nextLine().trim());
        if (cliente == null) { System.out.println("Cliente no existe."); return; }

        System.out.print("Código de bicicleta: "); System.out.flush();
        Bicicleta bici = encontrarBicicletaPorCodigo(sc.nextLine().trim());
        if (bici == null) { System.out.println("Bicicleta no existe."); return; }

        System.out.print("Cantidad: "); System.out.flush();
        int cant = leerEntero(sc);
        if (cant <= 0) { System.out.println("La cantidad debe ser mayor que 0."); return; }
        if (cant > bici.getInventario()) {
            System.out.println("Stock insuficiente. Disponible: " + bici.getInventario()); return;
        }

        bici.setInventario(bici.getInventario() - cant);
        Venta venta = new Venta(cliente, bici, cant);
        ventas.add(venta);

        System.out.printf("Venta registrada. ✔  Total: $%.2f%n", venta.getTotal());
        System.out.println("Stock restante [" + bici.getCodigo() + "]: " + bici.getInventario());
    }

    private static void listarVentas() {
        if (ventas.isEmpty()) { System.out.println("No hay ventas registradas."); return; }
        System.out.println("\nListado de ventas:");
        ventas.forEach(v -> System.out.println("  - " + v));
    }

    // ===================================================================
    //  REPORTES
    // ===================================================================

    /** Opción 10: Ventas del día actual */
    private static void reporteHoy() {
        LocalDate hoy = LocalDate.now();
        System.out.println("\n===== REPORTE DEL DÍA: " + hoy + " =====");
        imprimirReportePorFecha(hoy);
    }

    /** Opción 11: Ventas de una fecha específica */
    private static void reportePorFecha(Scanner sc) {
        System.out.print("Ingresa la fecha (YYYY-MM-DD): "); System.out.flush();
        String entrada = sc.nextLine().trim();
        try {
            LocalDate fecha = LocalDate.parse(entrada, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            System.out.println("\n===== REPORTE FECHA: " + fecha + " =====");
            imprimirReportePorFecha(fecha);
        } catch (DateTimeParseException e) {
            System.out.println("Formato de fecha inválido. Usa YYYY-MM-DD.");
        }
    }

    private static void imprimirReportePorFecha(LocalDate fecha) {
        List<Venta> filtradas = new ArrayList<>();
        for (Venta v : ventas) {
            if (v.getFecha().toLocalDate().equals(fecha)) filtradas.add(v);
        }
        if (filtradas.isEmpty()) {
            System.out.println("Sin ventas para esa fecha.");
            return;
        }
        double total = 0;
        for (Venta v : filtradas) {
            System.out.println("  " + v);
            total += v.getTotal();
        }
        System.out.printf("  ─────────────────────────────────%n");
        System.out.printf("  Ventas: %d  |  Total: $%.2f%n", filtradas.size(), total);
    }

    /** Opción 12: Ventas agrupadas por tipo de bicicleta */
    private static void reportePorTipo() {
        System.out.println("\n===== REPORTE POR TIPO DE BICICLETA =====");
        if (ventas.isEmpty()) { System.out.println("No hay ventas."); return; }

        Map<String, Double>  totales    = new LinkedHashMap<>();
        Map<String, Integer> cantidades = new LinkedHashMap<>();

        for (Venta v : ventas) {
            String tipo = v.getBicicleta().getTipo();
            totales.merge(tipo, v.getTotal(), Double::sum);
            cantidades.merge(tipo, v.getCantidad(), Integer::sum);
        }

        totales.forEach((tipo, monto) ->
            System.out.printf("  %-10s  Unidades: %3d  |  Total: $%.2f%n",
                    tipo, cantidades.get(tipo), monto));
    }

    /** Opción 13: Bicicleta con más unidades vendidas */
    private static void topBicicletaMasVendida() {
        System.out.println("\n===== TOP BICICLETA MÁS VENDIDA =====");
        if (ventas.isEmpty()) { System.out.println("No hay ventas."); return; }

        Map<String, Integer> unidadesPorCodigo = new HashMap<>();
        for (Venta v : ventas) {
            String cod = v.getBicicleta().getCodigo();
            unidadesPorCodigo.merge(cod, v.getCantidad(), Integer::sum);
        }

        String topCodigo = null;
        int    topUnidades = 0;
        for (Map.Entry<String, Integer> e : unidadesPorCodigo.entrySet()) {
            if (e.getValue() > topUnidades) {
                topUnidades = e.getValue();
                topCodigo   = e.getKey();
            }
        }

        Bicicleta b = encontrarBicicletaPorCodigo(topCodigo);
        System.out.printf("  🏆 %s %s [%s]  –  %d unidades vendidas%n",
                b.getMarca(), b.getModelo(), b.getCodigo(), topUnidades);
    }

    /** Opción 14: Cliente que más dinero gastó */
    private static void topClienteMayorCompra() {
        System.out.println("\n===== TOP CLIENTE (MAYOR COMPRA EN $) =====");
        if (ventas.isEmpty()) { System.out.println("No hay ventas."); return; }

        Map<String, Double> gastoPorDoc = new HashMap<>();
        for (Venta v : ventas) {
            String doc = v.getCliente().getDocumento();
            gastoPorDoc.merge(doc, v.getTotal(), Double::sum);
        }

        String topDoc   = null;
        double topGasto = 0;
        for (Map.Entry<String, Double> e : gastoPorDoc.entrySet()) {
            if (e.getValue() > topGasto) {
                topGasto = e.getValue();
                topDoc   = e.getKey();
            }
        }

        Cliente c = encontrarClientePorDocumento(topDoc);
        System.out.printf("  🏆 %s [%s]  –  Total comprado: $%.2f%n",
                c.getNombre(), c.getDocumento(), topGasto);
    }

    // ===================================================================
    //  PERSISTENCIA  (opciones 15 y 16)
    // ===================================================================

    /** Opción 15: Guarda los tres archivos CSV */
    private static void guardarDatos() {
        try {
            // ── bicicletas.csv ──────────────────────────────────────
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_BICICLETAS))) {
                for (Bicicleta b : bicicletas) {
                    pw.printf("%s;%s;%s;%s;%.2f;%d%n",
                            b.getCodigo(), b.getMarca(), b.getModelo(),
                            b.getTipo(), b.getPrecio(), b.getInventario());
                }
            }

            // ── clientes.csv ────────────────────────────────────────
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_CLIENTES))) {
                for (Cliente c : clientes) {
                    pw.printf("%s;%s;%s%n",
                            c.getDocumento(), c.getNombre(), c.getTelefono());
                }
            }

            // ── ventas.csv ──────────────────────────────────────────
            // Formato: id;fecha(ISO);docCliente;codBici;cantidad;total
            DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_VENTAS))) {
                for (Venta v : ventas) {
                    pw.printf("%d;%s;%s;%s;%d;%.2f%n",
                            v.getId(),
                            v.getFecha().format(fmt),
                            v.getCliente().getDocumento(),
                            v.getBicicleta().getCodigo(),
                            v.getCantidad(),
                            v.getTotal());
                }
            }

            System.out.println("Datos guardados correctamente. ✔");
            System.out.println("  → " + ARCHIVO_BICICLETAS);
            System.out.println("  → " + ARCHIVO_CLIENTES);
            System.out.println("  → " + ARCHIVO_VENTAS);

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    /** Opción 16: Carga los tres archivos CSV */
    private static void cargarDatos() {
        File fb = new File(ARCHIVO_BICICLETAS);
        File fc = new File(ARCHIVO_CLIENTES);
        File fv = new File(ARCHIVO_VENTAS);

        if (!fb.exists() || !fc.exists()) {
            System.out.println("No se encontraron archivos de datos. Guarda primero.");
            return;
        }

        bicicletas.clear();
        clientes.clear();
        ventas.clear();

        int cargadas = 0;

        // ── Bicicletas ───────────────────────────────────────────────
        try (BufferedReader br = new BufferedReader(new FileReader(fb))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length < 6) continue;
                double precio = Double.parseDouble(p[4].replace(",", "."));
                int    inv    = Integer.parseInt(p[5]);
                bicicletas.add(new Bicicleta(p[0], p[1], p[2], p[3], precio, inv));
                cargadas++;
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error leyendo bicicletas: " + e.getMessage());
        }

        // ── Clientes ─────────────────────────────────────────────────
        try (BufferedReader br = new BufferedReader(new FileReader(fc))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length < 3) continue;
                clientes.add(new Cliente(p[0], p[1], p[2]));
                cargadas++;
            }
        } catch (IOException e) {
            System.out.println("Error leyendo clientes: " + e.getMessage());
        }

        // ── Ventas ───────────────────────────────────────────────────
        if (fv.exists()) {
            DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
            try (BufferedReader br = new BufferedReader(new FileReader(fv))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    linea = linea.trim();
                    if (linea.isEmpty()) continue;
                    String[] p = linea.split(";");
                    if (p.length < 6) continue;
                    int      id       = Integer.parseInt(p[0]);
                    LocalDateTime fecha = LocalDateTime.parse(p[1], fmt);
                    Cliente  c        = encontrarClientePorDocumento(p[2]);
                    Bicicleta b       = encontrarBicicletaPorCodigo(p[3]);
                    if (c == null || b == null) continue; // referencia rota
                    int    cant  = Integer.parseInt(p[4]);
                    double total = Double.parseDouble(p[5].replace(",", "."));
                    ventas.add(new Venta(id, fecha, c, b, cant, total));
                    cargadas++;
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Error leyendo ventas: " + e.getMessage());
            }
        }

        System.out.println("Carga completa. ✔  Registros leídos: " + cargadas);
        System.out.println("  Bicicletas: " + bicicletas.size() +
                           "  |  Clientes: " + clientes.size() +
                           "  |  Ventas: "   + ventas.size());
    }

    // ===================================================================
    //  HELPERS – búsqueda
    // ===================================================================

    private static Bicicleta encontrarBicicletaPorCodigo(String codigo) {
        if (codigo == null) return null;
        for (Bicicleta b : bicicletas)
            if (b.getCodigo().equalsIgnoreCase(codigo)) return b;
        return null;
    }

    private static Cliente encontrarClientePorDocumento(String doc) {
        if (doc == null) return null;
        for (Cliente c : clientes)
            if (c.getDocumento().equalsIgnoreCase(doc)) return c;
        return null;
    }

    // ===================================================================
    //  HELPERS – lectura segura de consola
    // ===================================================================

    private static int leerEntero(Scanner sc) {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.print("Ingresa un número entero válido: "); System.out.flush();
            }
        }
    }

    private static double leerDouble(Scanner sc) {
        while (true) {
            try {
                String s = sc.nextLine().trim().replace(",", ".");
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un número decimal válido: "); System.out.flush();
            }
        }
    }

    private static String normalizarTipo(String tipo) {
        if (tipo == null) return null;
        String t = tipo.trim().toLowerCase();

        // 1) Reparar mojibake (UTF-8 leído como Latin-1 en algunas consolas)
        t = t.replace("ã±", "ñ").replace("ã¡","á").replace("ã©","é")
             .replace("ã­","í").replace("ã³","ó").replace("ãº","ú");

        // 2) Comparar CON tildes/ñ ANTES de normalizar (consola que sí envía UTF-8 correcto)
        if (t.equals("m") || t.equals("montaña")) return "Montaña";
        if (t.equals("r") || t.equals("ruta"))    return "Ruta";
        if (t.equals("u") || t.equals("urbana"))  return "Urbana";

        // 3) Quitar diacríticos como último recurso (e.g. "montana", "Montaña" con NFD roto)
        String sinTildes = java.text.Normalizer.normalize(t, java.text.Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        if (sinTildes.equals("montana")) return "Montaña";
        if (sinTildes.equals("ruta"))    return "Ruta";
        if (sinTildes.equals("urbana"))  return "Urbana";

        return null;
    }
}