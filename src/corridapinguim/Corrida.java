package corridapinguim;

import java.util.List;

// controle da logica da corrida
public class Corrida {
	private final List<Pinguins> participantes;
	private final int linhaDeChegada;

	public Corrida(List<Pinguins> participantes, int linhaDeChegada) {
		this.participantes = participantes;
		this.linhaDeChegada = linhaDeChegada;
	}
	
	 //inicia e executa as rodadas até que um vencedor apareça
	
	public Pinguins iniciar() throws InterruptedException {
		boolean terminou = false;
		Pinguins vencedor = null;

		System.out.println("\nTá na hora de correr, pinguins! 🐧");
		while (!terminou) {
			for (Pinguins pg : participantes) {
				pg.avancar();
				System.out.printf("%s: ", pg.getNome());
				for (int j = 0; j < pg.getPosicao(); j++) {
					System.out.println("❄️"); //simula uma corrida na neve
				}
				System.out.println("🐧");

				if (pg.getPosicao() >= linhaDeChegada) {
					terminou = true;
					vencedor = pg;
				}
			}
			Thread.sleep(500);
		}

		return vencedor;
	}
}
