package classes;

public class Jogo {
	private String nome;
	private double preco;
	private final double SALDO = 174.99;
	
	public Jogo(String nomeJogo, double precoJogo) {
		this.setNome(nomeJogo);
		this.setPreco(precoJogo);
	}
	
	
	public void compararPrecoXSaldo(){
		if(this.getPreco() <= SALDO) {
			double resto = SALDO - this.getPreco();
			System.out.println("Se comprar " + this.getNome() + ", é isso que resta do seu saldo: " + String.format("%.2f", resto) + "R$");
		}else {
			System.out.println("Seu saldo é insuficiente para comprar " + this.getNome() + "!");
		}
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public double getPreco() {
		return this.preco;
	}
	
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	public double getSALDO() {
		return this.SALDO;
	}
	
}
