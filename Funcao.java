package JogoDoBixo;

public class Funcao {
    public static void brincar(Animal a) {
        a.setFelicidade(a.getFelicidade() + 15);
        a.setEnergia(a.getEnergia() - 10);
        System.out.println("Você brincou com seu bichinho!");
        a.validarEstado();
    }

    public static void descansar(Animal a) {
        a.setEnergia(a.getEnergia() + 20);
        a.setFelicidade(a.getFelicidade() - 5);
        System.out.println("Seu bichinho descansou.");
        a.validarEstado();
    }

    public static void cuidarHigiene(Animal a) {
        a.setHigiene(a.getHigiene() + 25);
        a.setEnergia(a.getEnergia() - 5);
        System.out.println("Você deu banho no seu bichinho.");
        a.validarEstado();
    }

    public static void cuidarSaude(Animal a) {
        a.setSaude(a.getSaude() + 30);
        a.setEnergia(a.getEnergia() - 10);
        System.out.println("Você levou seu bichinho ao veterinário.");
        a.validarEstado();
    }

    public static void comer(Animal a) {
        a.setEnergia(a.getEnergia() + 15);
        a.setHigiene(a.getHigiene() - 10);
        System.out.println("Seu bichinho comeu.");
        a.validarEstado();
    }
}
