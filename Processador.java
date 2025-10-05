// Classe utilitária que recebe qualquer transporte (graças ao polimorfismo) e processa o cálculo da tarifa de forma genérica.
// Essa classe demonstra como o cliente não precisa saber se o transporte é terrestre, aéreo ou marítimo. Ele apenas chama "calcularTarifa".
public class Processador {
    public static void exibirTarifa(Transporte transporte, double v1, double v2) {
        System.out.println("Valor da tarifa: R$ " + transporte.calcularTarifa(v1, v2));
    }
}
