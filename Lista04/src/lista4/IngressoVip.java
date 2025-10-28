package lista4;
/**
 * QUESTÃO 03
 * Classe que repesenta um ingresso vip e que herda os atributos e metodos da classe Ingresso
 */
public class IngressoVip extends Ingresso {

	private double valoradd;
/**
 * Metodo construtor da classe
 * @param valor o valor do ingresso comum
 * @param valoradd o valor a mais do vip
 */
	public IngressoVip(double valor, double valoradd) {
		super(valor);
		this.valoradd = valoradd;
	}
	/**
	 * Metodo que calcular o valor do ingresso vip
	 */
	double soma = 0;
	public void imprimeValor() {
		super.imprimeValor();
		 soma = valor + valoradd;
		 System.out.println("Ingresso vip: " + soma);
		
	}
	public double getValoradd() {
		return valoradd;
	}
	public void setValoradd(double valoradd) {
		this.valoradd = valoradd;
	}

	
	
}
