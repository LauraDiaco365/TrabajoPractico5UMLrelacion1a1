public class Celular {
    private String imei;
    private String marca;
    private String modelo;
    private Bateria bateria;     // Agregación
    private Usuario usuario;     // Asociación bidireccional

    public Celular(String imei, String marca, String modelo, Bateria bateria, Usuario usuario) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.usuario = usuario;
        usuario.setCelular(this); // Establece la relación bidireccional
    }

    public String getImei() {
        return imei;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Bateria getBateria() {
        return bateria;
    }
}
