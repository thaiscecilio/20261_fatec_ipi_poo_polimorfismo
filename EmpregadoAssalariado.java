// hierarquia de classes
// representa somente o empregado assalariado
// altamente coesa
public class EmpregadoAssalariado extends Empregado {
    
    private double salario;

    //construtor
    public EmpregadoAssalariado(double salario) {
        this.salario = salario;
    }

    @Override
    public double calcularSalario() {
        return salario;
    }    
}
