class CuentaBancaria {
    private double saldo = 0;
    private String titular;

    public CuentaBancaria(String titular) {
        this.titular = titular;
    }

    public void depositar(double monto) {
        if(monto > 0) saldo += monto;
    }

    public void retirar(double monto) {
        if(monto <= saldo) saldo -= monto;
    }

    public double getSaldo() { return saldo; }
}