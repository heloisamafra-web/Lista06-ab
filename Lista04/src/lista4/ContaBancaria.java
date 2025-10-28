package lista4;
/**
 * QUESTAO 02
 * Classe que representa uma conta bancaria
 */
public class ContaBancaria {
	
	private String numeroDaConta;
	protected double saldo;
	/**
	 * Metodo construtor
	 * @param numeroDaConta o numero da conta do usuario
	 * @param saldo o saldo totl da conta
	 */
	public ContaBancaria(String numeroDaConta, double saldo) {
		this.numeroDaConta = numeroDaConta;
		this.saldo = saldo;
		
			}
	/**
	 * Metodo para sacar um determinado valor do saldo da conta se o valor for 
	 * maior que o saldo mostrara uma mensagem 
	 * @param valor o valor a ser sacado
	 */
	public void sacar(int valor) {
		this.saldo = this.saldo - valor;
		if (this.saldo < 0) {
			System.out.println("Saldo insuficiente");
		}
	}
	/**
	 * Metodo para depositar um valor na conta
	 * @param valor o valor a ser depositado
	 */
	public void depositar(int valor) {
		this.saldo = this.saldo + valor;
	}
	/**
	 * Metodo para chegar a conta, que traz as informaçoes pra mesma
	 */
	protected void checarConta() {
		System.out.println("\nNumero da conta " + this.numeroDaConta);
		System.out.println("Saldo " + this.saldo);
	}
	protected String getNumeroDaConta() {
		return numeroDaConta;
	}
	protected void setNumeroDaConta(String numeroDaConta) {
		this.numeroDaConta = numeroDaConta;
	}
	protected double getSaldo() {
		return saldo;
	}
	protected void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
}

