public abstract class Conta {
    private int numero;
    private int agencia;
    private String titular;
    private double saldo;
    private double tarifaMensal;

    public double depositar(double valor, double saldo){
        saldo = saldo + valor;
        setSaldo(saldo);
        IO.println("Depósito realizado, saldo atual da conta: ");
        return getSaldo();
    }


    public abstract double sacar(double saque, double saldo);

    public void exibirSaldo() {
        IO.println("Seu saldo é de: " + getSaldo());
    }

    public double calcularTarifaMensal(double tarifaMensal, double saldo) {
        saldo = tarifaMensal - saldo ;
        return saldo;
    }


    public Conta(int numero, int agencia, String titular, double saldo, double tarifaMensal) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = saldo;
        this.tarifaMensal = tarifaMensal;
    }


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getTarifaMensal() {
        return tarifaMensal;
    }

    public void setTarifaMensal(double tarifaMensal) {
        this.tarifaMensal = tarifaMensal;
    }
}
