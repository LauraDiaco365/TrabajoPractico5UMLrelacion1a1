public class Pasaporte {
    private int id;
    private String numero;
    private String fechaEmision;
    // Relaciones
    private Foto foto;         // Composición: parte del pasaporte
    private Titular titular;   // Asociación bidireccional

    private static int totalPasaportes = 0;

    // Constructor completo
    public Pasaporte(String numero, String fechaEmision, Foto foto, Titular titular) {
        totalPasaportes++;
        this.id = totalPasaportes;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = foto;
        this.titular = titular;
        titular.setPasaporte(this); // Establece la relación bidireccional
    }
      public Foto getFoto() {
        return foto;
    }
    public Titular getTitular() {
        return titular;
    }
    public static int getTotalPasaportes() {
        return totalPasaportes;
    }
}

