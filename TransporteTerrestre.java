// Implementação concreta da interface Transporte para transporte terrestre.
// Aplica o cálculo da tarifa com base na distância percorrida (km).
// O uso do polimorfismo permite que esta classe seja usada sem o cliente precisar conhecer os detalhes de como o cálculo é feito.
public class TransporteTerrestre implements Transporte {
    private double precoPorKm = 2.0; // valor fixo por km

    @Override
    public double calcularTarifa(double distanciaKm, double ignorado) {
        return distanciaKm * precoPorKm;
    }
}
