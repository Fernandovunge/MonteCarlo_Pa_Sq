import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MonteCarloParalel {


        private  final int NUMERO_PROCESSADORES = Runtime.getRuntime().availableProcessors();

/**
 *
 *     public static void main(String[] args) throws ExecutionException, InterruptedException {
 *         int iteracoesPorThread = 10_000_000;
 *
 *
 *
 *         long t1 = System.currentTimeMillis();
 *         calcularPIParalelo(iteracoesPorThread);
 *         long t2 = System.currentTimeMillis();
 *
 *         System.out.println("=".repeat(52));
 *         System.out.println("Processadores: " + NUMERO_PROCESSADORES);
 *         System.out.println("Tempo de execução (ms): " + (t2 - t1) + "ms");
 *     }
 *
 */

        /**
         *
         * @param nPorThread
         * @return double piEstimado;
         * @throws ExecutionException
         * @throws InterruptedException
         */
        public  double calcularPIParalelo(int nPorThread) throws ExecutionException, InterruptedException {
            ExecutorService executorService = Executors.newFixedThreadPool(NUMERO_PROCESSADORES);
            List<Future<Long>> resultados = new ArrayList<>();

            for (int i = 0; i < NUMERO_PROCESSADORES; i++) {
                resultados.add(executorService.submit(() -> {
                    long acertosLocais = 0;

                    for (int j = 0; j < nPorThread; j++) {
                        double x = gerar_numero_aleatorioThreadLocalRadom(-1,1);
                        double y = gerar_numero_aleatorioThreadLocalRadom(-1,1);
                        if ((x * x + y * y) <= 1) {
                            acertosLocais++;
                        }
                    }
                    return acertosLocais;
                }));
            }

            long totalAcertos = 0;
            for (Future<Long> f : resultados) {
                totalAcertos += f.get();
            }

            // CORREÇÃO: O total de pontos é (N de cada thread * quantidade de threads)
            long totalPontos = (long) nPorThread * NUMERO_PROCESSADORES;
            double piEstimado = 4.0 * totalAcertos / totalPontos;

            executorService.shutdown();
            return piEstimado;
        }

        /**
         *
         * @param limite_inferior
         * @param limite_superior
         * @return double ThreadLocalRandom.current().nextDouble()
         */
        public  double gerar_numero_aleatorioThreadLocalRadom(double limite_inferior, double limite_superior){
            //Estabelecer limite incluidno o lim inferior e exculido o superior => ...nextInt(min, max);
            //Incluido o limite superior ThreadLocalRadom.current().nextInt(min,max + 1)
            return  ThreadLocalRandom.current().nextDouble(limite_inferior,limite_superior );
        }
    }

