import java.util.ArrayList;
import java.util.Scanner;

public class CrudUsuario {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> usuarios = new ArrayList<>();

        int opcao;

        do {

            System.out.println("=====MENU====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("Digite o nome: ");

                    String nome = sc.nextLine();

                    usuarios.add(nome);

                    System.out.println("Usuário cadastrado com sucesso !!!");

                    break;

                case 2:

                    for (int i = 0; i < usuarios.size(); i++) {

                        System.out.println((i + " - " + usuarios.get(i)));
                    }
                    break;

                case 3:

                    System.out.println("Digite o índice: ");

                    int indice = sc.nextInt();

                    sc.nextLine();

                    System.out.println("Novo nome: ");

                    String novoNome = sc.nextLine();

                    usuarios.set(indice, novoNome);

                    System.out.println("Atualizado !!!");

                    break;

                case 4:

                    System.out.println("Digite o índice: ");

                    int excluir = sc.nextInt();

                    usuarios.remove(excluir);

                    System.out.println("Removido !!!");

                    break;

                case 0:

                    System.out.println("Encerrando...");

                    break;

                default:

                    System.out.println("Opção invalida !!!");

            }
        }
        while (opcao != 0);
    }
}


