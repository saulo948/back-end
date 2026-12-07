import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int senCorreta = 123;
            int tentativas = 3;
            boolean acessouLib = false;
            
            System.out.println("Insira seu usuário para continuar:");
            String nome = teclado.nextLine();
            
            while (tentativas > 0) {
                System.out.println("Insira sua senha:");
                int senha;
                
                try {
                    senha = Integer.parseInt(teclado.nextLine());
                } catch (NumberFormatException e) {
                    senha = -1; // Força erro de senha se digitar letras
                }
                
                if (senha == senCorreta) {
                    acessouLib = true;
                    break;
                } else {
                    tentativas--;
                    if (tentativas > 0) {
                        System.out.println("Senha incorreta, você tem " + tentativas + " tentativa(s).");
                    }
                }
            }
            
            if (acessouLib) {
                System.out.println("\nBem-vindo(a), " + nome + "! Acesso liberado.\n");
                
                String[] alunos = new String[3];
                String[] presencas = new String[3];
                double[] notas = new double[3];
                
                for (int i = 0; i < 3; i++) {
                    System.out.println("Insira o nome do " + (i + 1) + "º aluno:");
                    alunos[i] = teclado.nextLine();
                    
                    do {
                        System.out.println("Insira a presença (S - N):");
                        presencas[i] = teclado.nextLine().trim().toUpperCase();
                    } while (!presencas[i].equals("S") && !presencas[i].equals("N"));
                    
                    notas[i] = lerNota(teclado);
                }
                
                System.out.println("\n--------------------------------------------------");
                System.out.printf("%-15s %-8s %-12s %-10s%n", "Aluno", "Nota", "Presença", "Situação");
                System.out.println("--------------------------------------------------");
                
                for (int i = 0; i < 3; i++) {
                    String textoPresenca = presencas[i].equals("S") ? "Presente" : "Ausente";
                    String situacao = (notas[i] >= 7.0 && presencas[i].equals("S")) ? "APROVADO" : "ATENÇÃO";
                    
                    System.out.printf("%-15s %-8.1f %-12s %-10s%n", alunos[i], notas[i], textoPresenca, situacao);
                }
                
                System.out.println("====================================");
                System.out.println("       ENCERRAMENTO DO SISTEMA      ");
                System.out.println("====================================");
                System.out.println("Professor(a) " + nome + ", registros feitos.");
                System.out.println("manda um pix pra fortalecer");
                
            } else {
                System.out.println("Acesso negado.");
            }
        }
    }

    public static double lerNota(Scanner teclado) {
        double nota = -1;
        do {
            System.out.println("Insira a nota (0 a 10):");
            try {
                nota = Double.parseDouble(teclado.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                nota = -1;
            }
        } while (nota < 0 || nota > 10);
        return nota;
    }
}
