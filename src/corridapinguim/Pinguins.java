package corridapinguim;

import java.util.Random;

 //representa um pinguim participante da corrida

public class Pinguins {
	private final String nome;
	private int posicao;
	final Random sorteador = new Random();

	public Pinguins(String nome) {
		this.nome = nome;
		this.posicao = 0;
	}
	
	//avança de 1 a 3 passos de forma aleatória

	public void avancar() {
		int passos = sorteador.nextInt(3) + 1;
		posicao += passos;
	}

	public String getNome() {
		return nome;
	}

	public int getPosicao() {
		return posicao;
	}

}
