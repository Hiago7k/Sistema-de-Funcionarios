package SistemaFuncionarios;

import java.util.LinkedList;

public class FuncionarioService {
    private static LinkedList<Funcionario> funcionarios = new LinkedList<>();

    public static void cadastrarFuncionario(Funcionario funcionario){
        funcionarios.add(funcionario);
        System.out.printf("Cadastrado com sucesso: %s", funcionario.toString());

    }

    public static void  listarFuncionarios(){
        if (funcionarios.isEmpty()){
            System.out.printf("Nenhum funcionário cadastrado%n");
            return;
        }
        System.out.printf("-------------- Exibindo funcionários --------------%n");
        for (Funcionario f: funcionarios){
            System.out.printf("%s", f.toString());
        }

    }

    public static void custoTotalFolha(){
        if (funcionarios.isEmpty()){
            System.out.printf("Nenhum funcionário cadastrado%n");
            return;
        }
        double total = 0;
        double totalBonus  = 0;
        for (Funcionario f: funcionarios){
            total += f.getSalario();
            totalBonus += f.getBonus();
        }

        double totalComBonus = total + totalBonus;
        System.out.printf("**************************************%n");
        System.out.printf("Custo Folha total sem bonus R$ %.2f%n", total);
        System.out.printf("Custo Folha total com bonus R$ %.2f%n",totalComBonus );
        System.out.printf("**************************************%n");
    }

}
