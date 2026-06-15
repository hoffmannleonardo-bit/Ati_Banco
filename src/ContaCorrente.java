public class ContaCorrente extends ContaBancaria {
    private double limite;

    public ContaCorrente(String titular, double saldoInicial, double limite) {
        super(titular, saldoInicial);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        double saldoDisponivel = getSaldo() + this.limite;
        if (valor > 0 && valor <= saldoDisponivel) {
            setSaldo(getSaldo() - valor);
        } else {
            System.out.println("Erro [" + getTitular() + "]: Limite de saque excedido.");
        }
    }

    @Override
    public String extrato() {
        return super.extrato() + String.format("\nLimite Disponível: R$ %.2f", this.limite);
    }
}

