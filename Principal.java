	import java.util.Scanner;
public class Principal {

	    public static void main(String[] args) {
	Scanner teclado= new Scanner (System.in);
	int senCorreta = 123;
	int tentativas = 3;

	System.out.println("insira seu usuario para continuar");
	      Scanner scanner = new Scanner(System.in);
	      String nome = teclado.nextLine();
	boolean acessouLib = false;
	while 
	(tentativas >0) {
	System.out.println("insira sua senha");
	     int senha=teclado.nextInt();

	if   (senha == senCorreta) {
	acessouLib = true;
	break;
	}

	 else {
	  tentativas -- ;
	 }

	if (tentativas >0){
	System.out.println("senha incorreta, vc tem " + tentativas +" tentativas");

	 }
	}
	     
	if (acessouLib) {
	System.out.println("acesso 1 ");
	teclado.nextLine();

	String[] alunos = new String[3];
	String[] presencas = new String[3];
	double[] notas = new double[3];

	for (int i = 0; i < 3; i++) {
	System.out.println("insira o nome do aluno");
	alunos[i] = teclado.nextLine();

	do {
	System.out.println("insira a presenca (S ou N)");
	presencas[i] = teclado.nextLine().toUpperCase();
	} while (!presencas[i].equals("S") && !presencas[i].equals("N"));

	notas[i] = lerNota(teclado);
	}

	System.out.println("Aluno\tNota\tPresença\tSituação");
	for (int i = 0; i < 3; i++) {
	String textoPresenca = presencas[i].equals("S") ? "Presente" : "Ausente";
	String situacao;
	if (notas[i] >= 7.0 && presencas[i].equals("S")) {
	situacao = "APROVADO";
	} else {
	situacao = "ATENÇÃO";
	}
	System.out.println(alunos[i] + "\t" + notas[i] + "\t" + textoPresenca + "\t" + situacao);
	}

	System.out.println("====================================");
	System.out.println(" ENCERRAMENTO DO SISTEMA");
	System.out.println("====================================");
	System.out.println(" registros foram feitos");
	System.out.println("faz o pix pra fortalecer ");
	System.out.println("volte sempre");
	}

	else {
	  System.out.println("acesso negado, fim");
	  System.exit(0);
	}
	 }

	public static double lerNota(Scanner teclado) {
	double nota = -1;
	do {
	System.out.println("insira a nota");
	try {
	nota = Double.parseDouble(teclado.nextLine().replace(",", "."));
	} catch (Exception e) {
	nota = -1;
	}
	} while (nota < 0 || nota > 10);
	return nota;
	}
	   }
	
	
	
	
	
	
	
	
	
	

