package corridapinguim;

import java.util.Arrays;
import java.util.List;

//classe principal que inicializa o código

public class Principal {
	
	//constante que representa a posicao da linha de chegada
	public static final int LINHA_DE_CHEGADA = 50; 

	public static void main(String[] args) throws InterruptedException {
		//Arrays.asList -> usado por ser uma lista fixa, sem alterações de elementos/tamanho
		List<Pinguins> pinguins = Arrays.asList(
				new Pinguins("Kowalski"),
				new Pinguins("Recruta"), 
				new Pinguins("Capitão"));

		Corrida corrida = new Corrida(pinguins, LINHA_DE_CHEGADA);
		Pinguins vencedor = corrida.iniciar();

		System.out.println("\nVencedor: " + vencedor.getNome() + " venceu a corrida! 🐧");

	}

}
