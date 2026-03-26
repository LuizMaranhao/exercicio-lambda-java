/**
 * Interface funcional personalizada para filtragem de nomes.
 */
@FunctionalInterface
public interface FiltroNome {
    // Método que será implementado via Lambda
    boolean testar(String nome);
}
