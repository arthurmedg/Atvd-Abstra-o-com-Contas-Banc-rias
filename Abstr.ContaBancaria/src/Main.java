void main() {
    ContaCorrente cc = new ContaCorrente(123456-7, 1234, "arthur", 850, 12);
    ContaPoupanca cp = new ContaPoupanca(123, 1234, "arthurcp", 850, 0);
    ContaPessoaJuridica pj = new ContaPessoaJuridica(313, 123, "arthurpj", 850, 20, 1.5);

//    Conta Corrente
    IO.println(cc.sacar(100, cc.getSaldo()));
    IO.println(cc.depositar(200, cc.getSaldo()));
    IO.println(cc.getSaldo());
    IO.println(cc.calcularTarifaMensal(cc.getSaldo(), cc.getTarifaMensal()));


    IO.println("--------------------------------");


//  Conta Poupança
    IO.println(cp.sacar(100, cc.getSaldo()));
    IO.println(cp.depositar(200, cc.getSaldo()));
    IO.println(cp.getSaldo());
    IO.println(cp.calcularTarifaMensal(cp.getSaldo(), cp.getTarifaMensal()));

    IO.println("--------------------------------");


//    Conta Pessoa Juridica
    IO.println(pj.sacar(100, cc.getSaldo()));
    IO.println(pj.depositar(200, cc.getSaldo()));
    IO.println(pj.getSaldo());
    IO.println(pj.calcularTarifaMensal(pj.getSaldo(), pj.getTarifaMensal()));


}
