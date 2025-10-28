package lista4;

/**
 * QUESTÃO 03
 * Classe generica que representa um ingresso
 */
public class Ingresso {
	
	protected double valor;
/**
 * Metodo construtor da classe 
 * @param valor o valor do ingresso
 */
	public Ingresso(double valor) {
		this.valor = valor;
	}
	/**
	 * Metodo que imprime o valor do ingresso comum
	 */
	public void imprimeValor() {
		System.out.println("Ingresso comum: " + this.valor);
	}

}
