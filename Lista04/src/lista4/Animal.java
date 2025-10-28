package lista4;
/**
 * QUESTAO 01
 * Classe que representa um Animal generico 
 */
public class Animal {
	
	private String nome;
	private int idade;
	/**
	 * Metodo construtor da classe
	 * @param nome nome do animal
	 * @param idade idade do animal 
	 */
	public Animal(String nome, int idade) {
		this.idade = idade;
		this.nome = nome;
	}
	/**
	 * Metodo que avisa que o animal está emitindo u msom
	 */
	protected void emitirSom() {
		System.out.println("O animal está emitindo um som!");
	}
	protected String getNome() {
		return nome;
	}
	protected void setNome(String nome) {
		this.nome = nome;
	}
	protected int getIdade() {
		return idade;
	}
	protected void setIdade(int idade) {
		this.idade = idade;
	}


}
