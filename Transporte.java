// Interface genérica que define o comportamento comum para todos os tipos de transporte.
// Padrão utilizado: Polimorfismo.
// Justificativa: com uma interface única, o sistema pode tratar diferentes transportes, de forma genérica, deixando que cada implementação cuide de suas próprias regras.
public interface Transporte {
    
    // Os parâmetros (valor1, valor2) podem representar distância, peso, volume, etc.
    double calcularTarifa(double valor1, double valor2);
}
