package SistemaFuncionarios;

public class Gerente extends Funcionario implements Bonus{
    private int funcionariosSupervisionados;
    // bonus depende da quantidade de supervisionados

    public Gerente(String nome, String CPF, double salario, int funcionariosSupervisionados, String cargo) {
        super(nome, CPF, salario, cargo);
        this.funcionariosSupervisionados = funcionariosSupervisionados;
        this.calcularBonus();
    }

    public int getFuncionariosSupervisionados() {
        return funcionariosSupervisionados;
    }

    @Override
    public void calcularBonus() {
        double soma = 0;
        if (funcionariosSupervisionados > 10){
            soma = 1000.00;
        }

        if (funcionariosSupervisionados > 50){
            soma = 3000.00;
        }

        if (funcionariosSupervisionados > 100){
            soma = 7000.00;
        }

        this.setBonus(soma);
    }


    @Override
    public String toString() {
        return super.toString() + String.format(" subordinados %d Bonus R$ %.2f%n",
                this.getFuncionariosSupervisionados(),
                this.getBonus()
        );
    }
}
