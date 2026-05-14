import java.util.*;

public class TesteComPolimorfismo {
    public static void main(String[] args) {
        Random gerador = new Random();
        var empregados = new ArrayList<Empregado>(); // lista que armazena objetos do tipo Empregado (passam pelo teste É-UM empregado)
        for(int i = 0; i < 10; i++) {
            int tipo = gerador.nextInt(1, 5);
            switch (tipo) {
                case 1: {
                    double salario = gerador.nextDouble() * 1000 + 1600;
                    empregados.add(new EmpregadoAssalariado(salario));
                    break;
                }
                case 2: {
                    double salario = gerador.nextDouble() * 500 + 2000;
                    double comissao = gerador.nextDouble();
                    empregados.add(new EmpregadoAssalariadoComissionado(salario, comissao));
                    break;
                }
                case 3: {
                    double salario = gerador.nextDouble() * 1000 + 200;
                    double comissao = gerador.nextDouble();
                    double bonus = gerador.nextDouble() * 500;
                    empregados.add(new EmpregadoAssalariadoComissionadoBonificado(salario, comissao, bonus));
                    break;
                }
            }
        }
    }
}
