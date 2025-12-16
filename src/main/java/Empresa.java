public class Empresa {

    public static String formula = "salarioBase + bonus - imposto";

    public static double calcularSalarioLiquido(double salarioBase, double bonus, double imposto) {
        String expressao;
        expressao = formula.replace("salarioBase", Double.toString(salarioBase));
        expressao = expressao.replace("bonus", Double.toString(bonus));
        expressao = expressao.replace("imposto", Double.toString(imposto));

        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}