package lista4;
/**
 * QUESTÃO 2
 * Classe que representa uma conta corrente e que herda os atributos e metodos da classe Conta Bancaria
 */
public class ContaCorrente extends ContaBancaria {

	private double limiteChequeEspecial;
/**
 * 
 * Metodo construtor 
 * @param numeroDaConta numero da conta
 * @param saldo saldo total da conta
 * @param limiteChequeEspecial o limite da conta ( saldo = 100) ( limite = 50) tenho total = 150
 */
	public ContaCorrente(String numeroDaConta,double saldo,double limiteChequeEspecial) {
		super(numeroDaConta, saldo);
		this.limiteChequeEspecial = limiteChequeEspecial;
	}
	/**
	 * Metodo para sacar um valor com base no limite especial
	 */
	public void sacar(int valor) {
		if( valor > this.saldo + limiteChequeEspecial) {
			System.out.println("Não é possivel realizar essa ação");
		}
		else {
			this.saldo = this.saldo - valor;
		}
	/**
	 * 	Metodo para checar as informaçoes da conta
	 */
	}
	public void checarConta() {
		super.checarConta();
		System.out.println("\nLimite cheque " + limiteChequeEspecial);
	}
	public double getLimiteChequeEspecial() {
		return limiteChequeEspecial;
	}
	public void setLimiteChequeEspecial(double limiteChequeEspecial) {
		this.limiteChequeEspecial = limiteChequeEspecial;
	}
	
	
}
