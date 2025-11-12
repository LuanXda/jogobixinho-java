package JogoDoBixo;

import java.util.Scanner;

public class Execucao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal meuAnimal = null;

        System.out.print("Digite o nome do seu bichinho: ");
        String nome = sc.nextLine();

        System.out.println("Escolha o tipo de bichinho:");
        System.out.println("1 - Cachorro");
        System.out.println("2 - Gato");
        System.out.println("3 - Papagaio");
        int escolha = sc.nextInt();
        sc.nextLine(); 

        switch (escolha) {
            case 1:
                meuAnimal = new Cachorro();
                meuAnimal.setTipo("Cachorro");
                break;
            case 2:
                meuAnimal = new Gato();
                meuAnimal.setTipo("Gato");
                break;
            case 3:
                meuAnimal = new Papagaio();
                meuAnimal.setTipo("Papagaio");
                break;
            default:
                System.out.println("Opção inválida.");
                sc.close();
                return;
        }

        meuAnimal.setNome(nome);

        int opcao = -1;
        while (meuAnimal.getSaude() > 0 && opcao != 0) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Brincar");
            System.out.println("2 - Dormir/Descansar");
            System.out.println("3 - Higiene");
            System.out.println("4 - Saúde");
            System.out.println("5 - Comer");
            System.out.println("6 - Mostrar Status");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    Funcao.brincar(meuAnimal);
                    break;
                case 2:
                    Funcao.descansar(meuAnimal);
                    break;
                case 3:
                    Funcao.cuidarHigiene(meuAnimal);
                    break;
                case 4:
                    Funcao.cuidarSaude(meuAnimal);
                    break;
                case 5:
                    Funcao.comer(meuAnimal);
                    break;
                case 6:
                    meuAnimal.mostrarStatus();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }

        if (meuAnimal.getSaude() <= 0) {
            System.out.println("\nInfelizmente " + meuAnimal.getNome() + " não resistiu... 😢");
        }

        System.out.println("Jogo encerrado.");
        sc.close();
    }
}