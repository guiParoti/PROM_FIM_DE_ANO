package classes;

import java.util.ArrayList;
import java.util.Random;

public class Sortear {
	
	public ArrayList<Jogo> listaDeJogos = new ArrayList<>();
	public Random aleatorio = new Random();
	
	public void adicionarAoSorteio(Jogo jogo) {
		listaDeJogos.add(jogo);
	}
	
	public void sortear() {
		int indiceAleatorio = aleatorio.nextInt(listaDeJogos.size());
		Jogo jogoSorteado = listaDeJogos.get(indiceAleatorio);
		if(jogoSorteado.getPreco() <= jogoSorteado.getSALDO()) {
			System.out.println("\nO jogo escolhido foi: " + jogoSorteado.getNome());
		}else {
			System.out.println("\nSaldo insuficiente para esse jogo!\nJogo sorteado foi: " + jogoSorteado.getNome());
		}
	}


}
