package conta_bancaria;

public class ContaCorrente extends Conta {
    private static final double TARIFA_MENSAL = 12.0;

    public ContaCorrente(String numero, String agencia, String titular, double saldo) {
        super(numero, agencia, titular, saldo);
    }

    @Override
    public double calcularTarifaMensal() {
        return TARIFA_MENSAL;
    }
}
