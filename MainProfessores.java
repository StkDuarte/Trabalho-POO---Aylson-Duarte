package POO.Ex1.ComPOO;
import java.util.*;

public class MainProfessores {
    public static void main(String[] args){
        List<Professor> lista = new ArrayList<>();
        lista.add(new Horista("Fachini", 100));
        lista.add(new Horista("Felipe", 160)); // será limitado a 160
        lista.add(new DedicacaoExclusiva("Marcos Paulo", 2)); // mestre + doutor = 2
        lista.add(new Pesquisador("Ana", 3));

        System.out.println("Pagamentos do mês:");
        for(Professor p : lista){
            System.out.println(p);
        }

        // Total da folha
        double total = lista.stream().mapToDouble(Professor::calcularPagamento).sum();
        System.out.printf("Total da folha: R$ %.2f%n", total);
    }
}
