public class Funcionario {
    private double salarioBase;
    private double bonus;
    private double imposto;

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getImposto() {
        return imposto;
    }

    public void setImposto(double imposto) {
        this.imposto = imposto;
    }

    public double calcularSalarioLiquido() {
        return Empresa.calcularSalarioLiquido(this.salarioBase, this.bonus, this.imposto);
    }
}