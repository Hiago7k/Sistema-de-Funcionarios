package SistemaFuncionarios;

public class Desenvolvedor extends Funcionario {
   private String linguagem;
   private String senioridade;


    public Desenvolvedor(String nome, String CPF, double salario, String linguagem, String cargo, String senioridade) {
        super(nome, CPF, salario, cargo);
        this.linguagem = linguagem;
        this.senioridade = senioridade;
    }

    public String getLinguagem() {
        return linguagem;
    }

    @Override
    public void receberBonus(double valor) {
        super.receberBonus(valor);
    }
}
