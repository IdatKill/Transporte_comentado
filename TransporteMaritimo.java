// Implementação concreta da interface Transporte para transporte marítimo.
// A regra utilizada combina o volume da carga (m³) e a distância percorrida (km).
// O polimorfismo permite que o cliente use esta classe da mesma forma que as outras,
// sem precisar conhecer a regra interna de cálculo.
public class TransporteMaritimo implements Transporte {
    private double precoPorM3 = 5.0;
    private double precoPorKm = 0.5;

    @Override
    public double calcularTarifa(double volumeM3, double distanciaKm) {
        return (volumeM3 * precoPorM3) + (distanciaKm * precoPorKm);
    }
}
