package conta_bancaria;

//Classe abstrata Conta
abstract class Conta {
 private String numero;
 private String agencia;
 private String titular;
 private double saldo;

 public Conta(String numero, String agencia, String titular, double saldo) {
     this.numero = numero;
     this.agencia = agencia;
     this.titular = titular;
     this.saldo = saldo;
 }
 
 
 

 public String getNumero() {
	return numero;
}




public void setNumero(String numero) {
	this.numero = numero;
}




public String getAgencia() {
	return agencia;
}




public void setAgencia(String agencia) {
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




public void depositar(double valor) {
     if (valor > 0) {
         saldo += valor;
         System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
     } else {
         System.out.println("Valor de depósito inválido.");
     }
 }

 public void sacar(double valor) {
     if (valor > 0 && saldo >= valor) {
         saldo -= valor;
         System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
     } else {
         System.out.println("Saldo insuficiente ou valor inválido.");
     }
 }

 public void exibirSaldo() {
     System.out.println("Saldo atual: R$ " + saldo);
 }

 public abstract double calcularTarifaMensal();
}

