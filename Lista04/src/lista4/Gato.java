package lista4;

/**
 * QUESTAO 01
 * Classe que representa um gato e que herda os atributos e metodos da classe Animal
 */
public class Gato extends Animal {
	
	private int vidas;
	/**
	 * Metodo construtor 
	 * @param nome nome do gato
	 * @param idade idade do gato 
	 * @param vidas total vidas do gato 
	 */
	public Gato( String nome, int idade, int vidas) {
		super(nome, idade);
		this.vidas = vidas;
	}
	/**
	 * Metodo que mostra uma mensagem e o som do gato
	 */
	public void emitirSom() {
		super.emitirSom();
		System.out.println("MIAU MIAU BRRRR");
	}
	/**
	 * Metodo que mostra a mensagdm qwuanso o gato esta se lamebnd 
	 */
	public void tomarBanho() {
		System.out.println("O gato está se lambendo ");
	}
	/**
	 * Metodo que diminui as vidas do gato
	 * @param quantidade a quantidade de perdas
	 */
	public void perderVidas(int quantidade) {
		// ou if(this.vidas - quantidade <= 0)
		int verif = this.vidas - quantidade;
		if( verif <= 0 ) {
			System.out.println("O gatinho partiu dessa pra melhor");
		}
			else {
				this.vidas = this.vidas - quantidade;
			}
		}
		
	
	public void setVidas(int vidas) {
		this.vidas = vidas;
	}
	public int getVidas() {
		return this.vidas;
	}

}


