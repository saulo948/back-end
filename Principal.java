import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<Cliente> listcliente = new ArrayList<>();

        String userCorreto = "admin";
        int senCorreta = 123;
        int tentativas = 3;
        boolean acessouLib = false;

        // 1. TELA DE LOGIN
        while (tentativas > 0) {
            System.out.println("Insira seu usuario para continuar:");
            String nomeUsuario = teclado.nextLine();

            System.out.println("Insira sua senha:");
            int senha = Integer.parseInt(teclado.nextLine());

            if (nomeUsuario.equals(userCorreto) && senha == senCorreta) {
                acessouLib = true;
                break;
            } else {
                tentativas--;
                if (tentativas > 0) {
                    System.out.println("Usuario ou senha incorretos, vc tem " + tentativas + " tentativas.");
                }
            }
        }

        // 2. area de menu
        if (acessouLib) {
            System.out.println("\nAcesso liberado! Bem-vindo ao Deposito.");
            int opcao = 0;

            do {
                System.out.println("\n====================================");
                System.out.println("           MENU PRINCIPAL           ");
                System.out.println("====================================");
                System.out.println("1 - Incluir cliente");
                System.out.println("2 - Consultar cliente");
                System.out.println("3 - Relatorio de clientes");
                System.out.println("4 - Sair");
                System.out.print("Escolha uma opcao: ");

                try {
                    opcao = Integer.parseInt(teclado.nextLine());
                } catch (Exception e) {
                    opcao = -1;
                }

                switch (opcao) {
                    case 1:
                        System.out.println("\n--- CADASTRO DE CLIENTE ---");
                        System.out.print("Nome: ");
                        String nome = teclado.nextLine();

                        System.out.print("CPF: ");
                        String cpf = teclado.nextLine();

                        System.out.print("Idade: ");
                        int idade = Integer.parseInt(teclado.nextLine());

                        Cliente novoCliente = new Cliente(nome, cpf, idade);
                        listcliente.add(novoCliente);
                        System.out.println("Cliente cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.println("\n--- CONSULTAR CLIENTE ---");
                        System.out.print("Digite o CPF ou Nome para buscar: ");
                        String busca = teclado.nextLine();
                        boolean encontrou = false;

                        for (Cliente c : listcliente) {
                            if (c.getCpf().equalsIgnoreCase(busca) || c.getNome().equalsIgnoreCase(busca)) {
                                System.out.println("Cliente encontrado -> Nome: " + c.getNome() + " | CPF: " + c.getCpf() + " | Idade: " + c.getIdade());
                                encontrou = true;
                                break;
                            }
                        }

                        if (!encontrou) {
                            System.out.println("Cliente nao encontrado no sistema.");
                        }
                        break;

                    case 3:
                        System.out.println("\n====================================");
                        System.out.println("       RELATORIO DE CLIENTES        ");
                        System.out.println("====================================");
                        if (listcliente.isEmpty()) {
                            System.out.println("Nenhum cliente cadastrado ainda.");
                        } else {
                            for (Cliente c : listcliente) {
                                System.out.println("Nome: " + c.getNome() + "\t| CPF: " + c.getCpf() + "\t| Idade: " + c.getIdade());
                            }
                            System.out.println("Total de registros: " + listcliente.size());
                        }
                        break;

                    case 4:
                        System.out.println("\n====================================");
                        System.out.println("      ENCERRAMENTO DO SISTEMA       ");
                        System.out.println("====================================");
                        System.out.println("Volte sempre!");
                        break;

                    default:
                        System.out.println("Opcao invalida! Digite um numero de 1 a 4.");
                        break;
                }

            } while (opcao != 4);

        } else {
            System.out.println("Acesso negado, fim.");
            System.exit(0);
        }

        teclado.close();
    }
}



	
	
	
	
	
	
	
	

