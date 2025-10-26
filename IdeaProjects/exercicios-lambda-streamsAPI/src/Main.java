import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        List<Cliente> clientes = Arrays.asList(
                new Cliente("Ana", 25, 1200.50),
                new Cliente("Bruno", 17, 800.00),
                new Cliente("Carla", 30, 2300.75),
                new Cliente("Diego", 22, 900.00),
                new Cliente("Fernanda", 28, 3000.20),
                new Cliente("Eduardo", 19, 1500.00)
        );

        // 1. Filtrar apenas clientes maiores de idade
        System.out.println("Clientes maiores de idade:");
        clientes.stream()
                .filter(c -> c.getIdade() >= 18)
                .collect(Collectors.toList())
                .forEach(System.out::println);


        // 2. Mostrar nomes em ordem alfabética
        System.out.println("Nomes em ordem alfabética:");
        clientes.stream()
                .map(Cliente::getNome)
                .sorted()
                .forEach(System.out::println);

        // 3. Calcular média de valor gasto
        double mediaGastos = clientes.stream()
                .mapToDouble(Cliente::getValorGasto)
                .average()
                .orElse(0.0);
        System.out.printf("Média de gastos: R$ %.2f\n", mediaGastos);

        // 4. Top 3 clientes que mais gastaram
        System.out.println("Top 3 clientes que mais gastaram:");
        clientes.stream()
                .sorted((a, b) -> Double.compare(b.getValorGasto(), a.getValorGasto()))
                .limit(3)
                .forEach(System.out::println);



    }



}