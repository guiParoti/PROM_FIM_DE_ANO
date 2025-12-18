package classes;

public class Escolher {
	
	public static void main(String[] args) {
		
		Jogo stellar = new Jogo("Stellar Blade", 199.92);
		Jogo sekiro = new Jogo("Sekiro", 137.0);
		Jogo finalXvI = new Jogo("Final Fantasy XVI", 109.95);
		Jogo ghost = new Jogo("Ghost of Tsushina", 149.94);
		
		stellar.compararPrecoXSaldo();
		sekiro.compararPrecoXSaldo();
		finalXvI.compararPrecoXSaldo();
		ghost.compararPrecoXSaldo();
		
		Sortear sortear = new Sortear();
		sortear.adicionarAoSorteio(stellar);
		sortear.adicionarAoSorteio(sekiro);
		sortear.adicionarAoSorteio(finalXvI);
		sortear.adicionarAoSorteio(ghost);
		
		sortear.sortear();
		
	}

}
