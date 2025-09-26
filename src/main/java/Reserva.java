public class Reserva {
    private String fecha;
    private String hora;
    private ClienteReserva cliente; // Asociación unidireccional
    private Mesa mesa;              // Agregación

    public Reserva(String fecha, String hora, ClienteReserva cliente, Mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.cliente = cliente;
        this.mesa = mesa;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public ClienteReserva getCliente() {
        return cliente;
    }

    public Mesa getMesa() {
        return mesa;
    }
}
