public class EmpregadoAssalariadoComissionadoBonificado extends Empregado {
    // se herda de Empregado (abstrato) deve sobrescrever o método calcularSalario obrigatoriamente
    
    double salario, comissao, bonus;

    // construtor
    public EmpregadoAssalariadoComissionadoBonificado(double salario, double comissao, double bonus) {
        this.salario = salario;
        this.comissao = comissao;
        this.bonus = bonus;

    }
    
    @Override
    public double calcularSalario() {
        return salario + salario * comissao + bonus;
    }
}
