public class EmpregadoHorista extends Empregado {

    private int horasTrabalhadas;
    private double valorHora;

    // construtor
    public EmpregadoHorista(int horasTrabalhadas, double valorHora) {
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabalhadas * valorHora;
    }
    
}
