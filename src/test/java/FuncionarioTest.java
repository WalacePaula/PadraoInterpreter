import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveCalcularSalarioLiquidoComTodosComponentes() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(2000.0);
        funcionario.setBonus(500.0);
        funcionario.setImposto(200.0);

        assertEquals(2300.0, funcionario.calcularSalarioLiquido());
    }

    @Test
    void deveCalcularSalarioLiquidoComBonusZerado() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(3500.0);
        funcionario.setBonus(0.0);
        funcionario.setImposto(500.0);

        assertEquals(3000.0, funcionario.calcularSalarioLiquido());
    }

    @Test
    void deveCalcularSalarioLiquidoComApenasSalarioBase() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(1000.0);
        funcionario.setBonus(0.0);
        funcionario.setImposto(0.0);

        assertEquals(1000.0, funcionario.calcularSalarioLiquido());
    }

    @Test
    void deveCalcularSalarioLiquidoComImpostoAlto() {
        Funcionario funcionario = new Funcionario();
        funcionario.setSalarioBase(5000.0);
        funcionario.setBonus(1000.0);
        funcionario.setImposto(1500.0);

        assertEquals(4500.0, funcionario.calcularSalarioLiquido());
    }
}