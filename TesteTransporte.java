// Classe principal para testar as implementações.
// Aqui é possível observar a aplicação de Polimorfismo, todas as instâncias de Transporte são manipuladas de forma genérica, mas cada uma aplica sua própria regra de cálculo de tarifa.
public class TesteTransporte {
    public static void main(String[] args) {
        Transporte terrestre = new TransporteTerrestre();
        Transporte aereo = new TransporteAereo();
        Transporte maritimo = new TransporteMaritimo();

        // Testando as tarifas
        System.out.println("Tarifa terrestre (100km): R$ " + terrestre.calcularTarifa(100, 0));
        System.out.println("Tarifa aérea (50kg): R$ " + aereo.calcularTarifa(50, 0));
        System.out.println("Tarifa marítima (20m³, 200km): R$ " + maritimo.calcularTarifa(20, 200));

        // Exemplo com a classe Processador
        Processador.exibirTarifa(terrestre, 150, 0);
    }
}
