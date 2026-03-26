import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe principal para exercitar Lambdas e Streams em Java.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Criando a lista de nomes original
        List<String> nomes = Arrays.asList("Ana", "Bruno", "Carlos", "Amanda", "Beatriz", "Aline");

        // 2. Instanciando a interface funcional via Expressão Lambda
        // A lógica verifica se o nome começa com "A" (ignorando maiúsculas/minúsculas)
        FiltroNome filtro = (nome) -> nome.toUpperCase().startsWith("A");

        System.out.println("--- Lista Original ---");
        System.out.println(nomes);

        // 3. Utilizando stream() e filter() com a Lambda
        // Aqui passamos o método 'testar' da nossa interface funcional
        List<String> nomesFiltrados = nomes.stream()
                .filter(filtro::testar)
                .collect(Collectors.toList());

        // 4. Exibindo os resultados no console
        System.out.println("\n--- Nomes que começam com 'A' ---");
        nomesFiltrados.forEach(System.out::println);

        System.out.println("\nProcesso de filtragem finalizado.");
    }
}