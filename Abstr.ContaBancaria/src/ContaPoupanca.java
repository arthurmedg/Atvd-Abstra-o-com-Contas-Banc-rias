public class ContaPoupanca extends Conta{

    public ContaPoupanca(int numero, int agencia, String titular, double saldo, double tarifaMensal) {
        super(numero, agencia, titular, saldo, tarifaMensal);
    }

    @Override
    public double sacar(double saque, double saldo) {
        saldo = saldo - saque;
        setSaldo(saldo);
        IO.println("Seu saldo ficou: " + getSaldo());
        IO.print("Saque realizado, valor: ");
        return saque;
    }

    @Override
    public double calcularTarifaMensal(double saldo, double tarifaMensal) {
        saldo = saldo - tarifaMensal;
        return saldo;
    }
}
