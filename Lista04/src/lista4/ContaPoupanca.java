package lista4;
/**
 * QUESTÃO 02
 * Classe que representa uma conta poupança e que herda os atributos e metodos da classe Conta Bancaria
 */
public class ContaPoupanca extends ContaBancaria{
	
	double taxaDeRendimento;
/**
 * 
 * Metodo construtor
 * @param numeroDaConta numero da conta
 * @param saldo saldo da conta 
 * @param taxaDeRendimento a taxa de rendimento da conta
 */
	public ContaPoupanca(String numeroDaConta, double saldo, double taxaDeRendimento) {
		super(numeroDaConta, saldo);
		this.taxaDeRendimento = taxaDeRendimento;
	}
	/**
	 * Metodo que calcula o novo saldo com base na taxa
	 */
	public void calcularNovoSaldo() {
		this.saldo = this.saldo* taxaDeRendimento;
	}
	/**
	 * Metodo que mostra as informaçoes da conta
	 */
	public void checarConta() {
		super.checarConta();
		System.out.println("\nTaxa de Rendimento " +  taxaDeRendimento);
		System.out.println("Novo saldo " + this.saldo);
	
	}

	public double getTaxaDeRendimento() {
		return taxaDeRendimento;
	}

	public void setTaxaDeRendimento(double taxaDeRendimento) {
		this.taxaDeRendimento = taxaDeRendimento;
	}

}
