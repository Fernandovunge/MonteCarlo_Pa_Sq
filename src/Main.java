//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        final int N = 10_000_000;
        final int PROCESSADORES = Runtime.getRuntime().availableProcessors();

        MonteCarloParalel paralelo = new MonteCarloParalel();
        MonteCarloSequencial sequencial = new MonteCarloSequencial();

        // Listas para armazenar resultados das 5 execuções
        List<Double> listaPiParalelo = new ArrayList<>();
        List<Double> listaTemposParalelos = new ArrayList<>();
        List<Double> listaTemposSeq = new ArrayList<>();

        System.out.println("=".repeat(52));
        System.out.println("| Calculo de PI");
        System.out.println("| Por: Fernando dos Santos A.Vunge - (Euryss Vunge)");
        System.out.println("=".repeat(52));

        for (int i = 1; i <= 5; i++) {
            // Execução Sequencial
            long t1Seq = System.nanoTime();
            double piSeq = sequencial.calcularPI(N);
            double tempoSeqMS = (System.nanoTime() - t1Seq) / 1_000_000.0;

            // Execução Paralela
            long t1Par = System.nanoTime();
            // Passamos N/PROCESSADORES para manter a carga total de trabalho igual à sequencial
            double piPar = paralelo.calcularPIParalelo(N / PROCESSADORES);
            double tempoParMS = (System.nanoTime() - t1Par) / 1_000_000.0;

            // Salvar para estatística
            listaPiParalelo.add(piPar);
            listaTemposParalelos.add(tempoParMS);
            listaTemposSeq.add(tempoSeqMS);

            double speedUp = tempoSeqMS / tempoParMS;
            double eficiencia = (speedUp / PROCESSADORES) * 100;

            System.out.printf("EXECUÇÃO #%d\n", i);
            System.out.printf("| Sequencial Pi: %10.6f | Tempo: %10.2f ms\n", piSeq, tempoSeqMS);
            System.out.printf("| Paralelo Pi:   %10.6f | Tempo: %10.2f ms\n", piPar, tempoParMS);
            System.out.printf("| SpeedUp: %.2f x       | Eficiência: %.2f%%\n", speedUp, eficiencia);
            System.out.println("-".repeat(52));
        }

        exibirEstatisticas(listaPiParalelo, listaTemposParalelos,listaTemposSeq);
    }

    private static void exibirEstatisticas(List<Double> pis, List<Double> temposPar, List<Double> temposSeq) {
        double somaPi = 0;
        double somaTemposPar = 0;
        double somaTemposSeq = 0;

        double melhorPi = pis.get(0);
        double piorPi = pis.get(0);

        for (int i = 0; i < pis.size(); i++) {
            double valorAtual = pis.get(i);
            somaPi += valorAtual;
            somaTemposPar += temposPar.get(i);
            somaTemposSeq += temposSeq.get(i);

            // Lógica de proximidade com Math.PI
            if (Math.abs(valorAtual - Math.PI) < Math.abs(melhorPi - Math.PI)) melhorPi = valorAtual;
            if (Math.abs(valorAtual - Math.PI) > Math.abs(piorPi - Math.PI)) piorPi = valorAtual;
        }

        double mediaPi = somaPi / pis.size();
        double mediaTempoPar = somaTemposPar / temposPar.size();
        double mediaTempoSeq = somaTemposSeq / temposSeq.size();

        // Cálculo do Desvio Padrão
        double somaQuadrados = 0;
        for (double p : pis) {
            somaQuadrados += Math.pow(p - mediaPi, 2);
        }
        double desvioPadrao = Math.sqrt(somaQuadrados / pis.size());

        // Indicadores de Performance Médios
        double speedUpMedio = mediaTempoSeq / mediaTempoPar;
        int cores = Runtime.getRuntime().availableProcessors();

        System.out.println("\n" + "=".repeat(18) + " ESTATÍSTICAS FINAIS " + "=".repeat(18));
        System.out.printf("• Pi Médio (5 exec):      %.6f\n", mediaPi);
        System.out.printf("• Desvio Padrão:         %.8f\n", desvioPadrao);
        System.out.printf("• Melhor Valor Obtido:   %.6f\n", melhorPi);
        System.out.printf("• Pior Valor Obtido:     %.6f\n", piorPi);
        System.out.println("-".repeat(52));
        System.out.printf("• Tempo Médio Seq:       %.2f ms\n", mediaTempoSeq);
        System.out.printf("• Tempo Médio Par:       %.2f ms\n", mediaTempoPar);
        System.out.printf("• SpeedUp:         %.2f x\n", speedUpMedio);
        System.out.printf("• Eficiência Média:      %.2f%%\n", (speedUpMedio / cores) * 100);
        System.out.println("=".repeat(52));
    }

}
