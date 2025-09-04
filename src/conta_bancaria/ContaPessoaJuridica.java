package conta_bancaria;

public class ContaPessoaJuridica extends Conta {
    private static final double TARIFA_MENSAL = 20.0;
    private static final double TAXA_SAQUE = 1.5;

    public ContaPessoaJuridica(String numero, String agencia, String titular, double saldo) {
        super(numero, agencia, titular, saldo);
    }

    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor + TAXA_SAQUE;
        if (valor > 0 && getSaldo() >= valorComTaxa) {
            setSaldo(getSaldo() - valorComTaxa);
            System.out.println("Saque de R$ " + valor + " realizado com sucesso. Taxa de saque: R$ " + TAXA_SAQUE);
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }


    @Override
    public double calcularTarifaMensal() {
        return TARIFA_MENSAL;
    }
}
