import java.util.Scanner;

public class Dados {
    private String nome;
    private int idade;
    private String cpf;

    public Dados(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }
    public Dados() {
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void cadastraDados(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome: ");
        String n = sc.nextLine();
        System.out.println("Digite a idade: ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.println("Digite o CPF: ");
        String c = sc.nextLine();
        setNome(n);
        setIdade(i);
        setCpf(c);
        sc.close();
    }
    public void mostraDados(){
        System.out.println("\n---------Dados----------");
        System.out.println("\nNome: "+ getNome());
        System.out.println("\nIdade: "+ getIdade());
        System.out.println("\nCPF: "+ getCpf());
    }

    


}
