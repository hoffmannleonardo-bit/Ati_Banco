public class Main {
    public static void main(String[] args) {
        ContaBancaria cc = new ContaCorrente("Ana Silva", 1000.0, 500.0);
        ContaBancaria cp = new ContaPoupanca("Carlos Souza", 2000.0, 0.01);

        cc.depositar(200.0);
        cc.sacar(1600.0);

        cp.depositar(500.0);
        ((ContaPoupanca) cp).renderJuros();
        cp.sacar(300.0);

        ContaBancaria[] contas = { cc, cp };

        System.out.println("\n--- IMPRESSÃO DOS EXTRATOS ---\n");
        for (ContaBancaria conta : contas) {
            System.out.println(conta.extrato());
            System.out.println("--------------------------------------------");
        }
    }
}