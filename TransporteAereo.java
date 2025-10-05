// Implementação concreta da interface Transporte para transporte aéreo.
// A regra de negócio aqui leva em consideração o peso da carga (kg).
// Justificativa do padrão: cada classe implementa sua própria regra, sem necessidade de alterar código em outras classes (princípio Open/Closed).
public class TransporteAereo implements Transporte {
    private double precoPorKg = 10.0; // valor fixo por kg

    @Override
    public double calcularTarifa(double pesoKg, double ignorado) {
        return pesoKg * precoPorKg;
    }
}
