public class Cliente {

//declarando de variaveis "dos clientes"
private final String nome;
private final String cpf;
private final int idade;

 //tranca os dados
    public Cliente(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    //destranca os dados "pra qm tem a senha no caso"
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getIdade() {
        return idade;
    }


















    }











