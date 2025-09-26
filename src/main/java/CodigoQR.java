public class CodigoQR {
    private String valor;
    private UsuarioQR usuario; // Asociación unidireccional

    public CodigoQR(String valor, UsuarioQR usuario) {
        this.valor = valor;
        this.usuario = usuario;
    }

    public String getValor() {
        return valor;
    }

    public UsuarioQR getUsuario() {
        return usuario;
    }
}