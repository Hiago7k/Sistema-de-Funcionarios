package SistemaFuncionarios;

public class Analista extends Funcionario implements Bonus {
    private String especialidade;
    //Recebe um adicional fixo pela especialidade.

    public Analista(String nome, String CPF, double salario, String especialidade, String cargo) {
        super(nome, CPF, salario, cargo);
        this.especialidade = especialidade;
        this.calcularBonus();
    }


    public String getEspecialidade() {
        return especialidade;
    }

    @Override
    public void calcularBonus() {
        double soma = 0;
        if (especialidade.equalsIgnoreCase("Negócios")) {
            soma = 600;
        }


        if (especialidade.equalsIgnoreCase("MBA")) {
            soma = 1000;
        }

        this.setBonus(soma);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" Especialização %s | Bonus R$ %.2f%n ",
                this.getEspecialidade(),
                this.getSalario()
        );
    }

}
