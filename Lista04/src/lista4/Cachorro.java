package lista4;
/**
 * QUESTAO 01
 *  Classe que representa um gato e que herda os atributos e metodos da classe Animal
 */
public class Cachorro extends Animal {

	private String raca;
	
	/**
	 * Metodo construtor
	 * @param nome o nome do cachorro 
	 * @param idade a idade do cachorro 
	 * @param raca e a raça do cachorro
	 */
	public Cachorro(String nome, int idade, String raca) {
		super(nome, idade);
		this.raca = raca;
	}
	/**
	 * Metodo que retorna o som do animal 
	 */
	public void emitirSom() {
		super.emitirSom();
		System.out.println("AU AU");
	}
	/**
	 * Metodo que avisa quando o cachorro for abanar o rabo
	 */
	public void abanarRabo() {
		System.out.println("O cachorro está abanando o rabinho");
	}
	
	public void setRaca(String raca) {
		this.raca = raca;
	}
	public String getRaca() {
		return this.raca;
	}

}
