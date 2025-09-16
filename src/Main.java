import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        funcionarios.removeIf(f -> f.getNome().equals("João"));

        System.out.println("\n====================================================");
        System.out.println("Imprimir todos os funcionários com todas suas informações,");
        System.out.println("====================================================");

        funcionarios.forEach(System.out::println);

        funcionarios.forEach(f -> f.setSalario(f.getSalario().multiply(new BigDecimal("1.10"))));

        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("\n====================================================");
        System.out.println("Imprimir os funcionários, agrupados por função");
        System.out.println("====================================================");

        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\n--- Função: " + funcao + " ---");
            lista.forEach(System.out::println);
        });

        System.out.println("\n====================================================");
        System.out.println("Imprimir os funcionários que fazem aniversário no mês 10 e 12");
        System.out.println("====================================================");

        funcionarios.stream().filter(f -> {
            int mes = f.getDataNascimento().getMonthValue();
            return mes == 10 || mes == 12;
        }).forEach(System.out::println);

        System.out.println("\n====================================================");
        System.out.println("Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade");
        System.out.println("====================================================");

        funcionarios.stream().min(Comparator.comparing(Funcionario::getDataNascimento))
                .ifPresent(f -> {
                    int idade = LocalDate.now().getYear() - f.getDataNascimento().getYear();
                    System.out.println("Nome: " + f.getNome() + " | Idade: " + idade);
                });

        System.out.println("\n====================================================");
        System.out.println("Imprimir a lista de funcionários por ordem alfabética");
        System.out.println("====================================================");

        funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome)).forEach(System.out::println);

        BigDecimal total = new BigDecimal("0");
        for(Funcionario funcionario : funcionarios){
            total = total.add(funcionario.getSalario());
        }

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        System.out.println("\n====================================================");
        System.out.println("Imprimir o total dos salários dos funcionários");
        System.out.println("====================================================");

        System.out.println(nf.format(total));

        System.out.println("\n====================================================");
        System.out.println("Imprimir quantos salários mínimos ganha cada funcionário");
        System.out.println("====================================================");

        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        funcionarios.forEach(f -> {
            BigDecimal quantosSalarios = f.getSalario().divide(salarioMinimo, 2, RoundingMode.DOWN);
            System.out.println(f.getNome() + "  ganha " + quantosSalarios + " salários mínimos");
        });
    }
}