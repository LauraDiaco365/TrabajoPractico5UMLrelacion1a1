public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad clave;     // Composición
    private TitularCuenta titular;    // Asociación bidireccional

    public CuentaBancaria(String cbu, double saldo, ClaveSeguridad clave, TitularCuenta titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = clave;
        this.titular = titular;
        titular.setCuenta(this); // Establece la relación bidireccional
    }

    public String getCbu() {
        return cbu;
    }

    public double getSaldo() {
        return saldo;
    }

    public ClaveSeguridad getClave() {
        return clave;
    }

    public TitularCuenta getTitular() {
        return titular;
    }
}
