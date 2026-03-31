public class ContaCorrente extends Conta{

    @Override
    public double sacar(double saque, double saldo) {
        saldo = saldo - saque;
        setSaldo(saldo);
        IO.println("Seu saldo após o saque: " + getSaldo());
        IO.print("Saque realizado, valor: ");
        return saque;
    }


    public ContaCorrente(int numero, int agencia, String titular, double saldo, double tarifaMensal) {
        super(numero, agencia, titular, saldo, tarifaMensal);
    }


}
