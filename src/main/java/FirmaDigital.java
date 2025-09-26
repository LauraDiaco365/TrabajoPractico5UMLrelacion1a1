public class FirmaDigital {
    private String codigoHash;
    private String fecha;
    private UsuarioFirma usuario; // Agregación

    public FirmaDigital(String codigoHash, String fecha, UsuarioFirma usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    public String getCodigoHash() {
        return codigoHash;
    }

    public String getFecha() {
        return fecha;
    }

    public UsuarioFirma getUsuario() {
        return usuario;
    }
}
