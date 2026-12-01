package SistemaFuncionarios;

public class Desenvolvedor extends Funcionario implements Bonus {
    private String linguagem;
    private String senioridade;

    public Desenvolvedor(String nome, String CPF, double salario, String linguagem, String cargo, String senioridade) {
        super(nome, CPF, salario, cargo);
        this.linguagem = linguagem;
        this.senioridade = senioridade;
        this.calcularBonus();
    }

    public String getSenioridade() {
        return senioridade;
    }

    public String getLinguagem() {
        return linguagem;
    }

    @Override
    public void calcularBonus() {
        double soma = 0;
        if (this.senioridade.equalsIgnoreCase("Junior")) {
            soma = 600.00;
        }

        if (this.senioridade.equalsIgnoreCase("Pleno")) {
            soma = 800.00;
        }

        if (this.senioridade.equalsIgnoreCase("Senior")) {
            soma = 1000.00;
        }

        this.setBonus(soma);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" Linguagem %s | Senerioridade %s | Bonus R$ %.2f%n",
                this.getLinguagem(),
                this.getSenioridade(),
                this.getBonus()
        );
    }
}
