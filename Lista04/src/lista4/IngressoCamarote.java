package lista4;
/**
 * QUESTÃO 3
 * Classe que representa um ingresso de camarote e que herda os atributos e metodos da classe Igresso Vip
 */
public class IngressoCamarote extends IngressoVip {
	
	private String localizacao;
/**
 * Metodo construtor
 * @param valor valor do ingresso comum
 * @param valoradd valor adicionado do ingresso vip
 * @param localizacao localizalçao do camarote
 */
	public IngressoCamarote(double valor, double valoradd, String localizacao) {
		super(valor, valoradd);
		this.localizacao = localizacao;
	}
	/**
	 * Metodo que imprime o valor do ingresso do camarote
	 */
	public void imprimeValor() {
		super.imprimeValor();
		System.out.println("Ingresso Camarote: " + localizacao + " " + super.soma);


	}
	public String getLocalizacao() {
		return localizacao;
	}
	public void setLocalizacao(String localizacao) {
		this.localizacao = localizacao;
	}
	
}
