package JogoDoBixo;

public class Animal {
	private String nome;
	private String tipo;
	private Integer energia;
	private Integer saude;
	private Integer felicidade;
	private Integer higiene;

	public Animal(String tipo) {
		this.tipo = tipo;
		this.energia = 100;
		this.saude = 100;
		this.felicidade = 100;
		this.higiene = 100;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getEnergia() {
		return energia;
	}

	public void setEnergia(Integer energia) {
		this.energia = energia;
	}

	public Integer getFelicidade() {
		return felicidade;
	}

	public void setFelicidade(Integer felicidade) {
		this.felicidade = felicidade;
	}

	public Integer getHigiene() {
		return higiene;
	}

	public void setHigiene(Integer higiene) {
		this.higiene = higiene;
	}

	public Integer getSaude() {
		return saude;
	}

	public void setSaude(Integer saude) {
		this.saude = saude;
	}

	public void validarEstado() {
		if (felicidade <= 0) {
			saude -= 20;
			System.out.println("Seu bichinho está triste! Perdeu 20 de saúde.");
		}
		if (energia <= 0) {
			felicidade -= 10;
			System.out.println("Seu bichinho está exausto! Perdeu 10 de felicidade.");
		}
		if (higiene <= 0) {
			saude -= 15;
			System.out.println("Seu bichinho está sujo! Perdeu 15 de saúde.");
		}
		if (saude <= 0) {
			System.out.println("Infelizmente seu bichinho morreu 😢");
		}
	}

	public void mostrarStatus() {
		System.out.println("Nome: " + nome);
		System.out.println("Tipo: " + tipo);
		System.out.println("Energia: " + energia);
		System.out.println("Saúde: " + saude);
		System.out.println("Felicidade: " + felicidade);
		System.out.println("Higiene: " + higiene);
	}
}
