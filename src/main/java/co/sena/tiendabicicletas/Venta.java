package co.sena.tiendabicicletas;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta {
    private static int contador = 1;

    private int id;
    private LocalDateTime fecha;
    private Cliente cliente;
    private Bicicleta bicicleta;
    private int cantidad;
    private double total;

    public Venta(Cliente cliente, Bicicleta bicicleta, int cantidad) {
        this.id = contador++;
        this.fecha = LocalDateTime.now();
        this.cliente = cliente;
        this.bicicleta = bicicleta;
        this.cantidad = cantidad;
        this.total = calcularTotal();
    }

    // Constructor útil para cargar desde archivo (persistencia)
    public Venta(int id, LocalDateTime fecha, Cliente cliente, Bicicleta bicicleta, int cantidad, double total) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.bicicleta = bicicleta;
        this.cantidad = cantidad;
        this.total = total;
        if (id >= contador) contador = id + 1; // mantiene IDs consecutivos
    }

    public double calcularTotal() {
        return bicicleta.getPrecio() * cantidad;
    }

    public int getId() { return id; }
    public LocalDateTime getFecha() { return fecha; }
    public Cliente getCliente() { return cliente; }
    public Bicicleta getBicicleta() { return bicicleta; }
    public int getCantidad() { return cantidad; }
    public double getTotal() { return total; }

    public String getFechaFormateada() {
        return fecha.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    @Override
    public String toString() {
        return "Venta #" + id +
                " | Fecha: " + getFechaFormateada() +
                " | Cliente: " + cliente.getNombre() +
                " | Bicicleta: " + bicicleta.getCodigo() +
                " | Cantidad: " + cantidad +
                " | Total: $" + total;
    }
}