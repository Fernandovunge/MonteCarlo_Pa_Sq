import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class MonteCarloSequencial {

    private static Random numeroAleatorio = new Random(100);

    public double gerar_numero_aleatorio(double limite_inferior, double limite_superior){
        return numeroAleatorio.nextDouble(limite_inferior,limite_superior);
    }

    public   double gerar_numero_aleatorioThreadLocalRadom(double limite_inferior, double limite_superior){
        //estabelecer limite incluidno o lim inferior e exculido o superior => ...nextInt(min, max);
        //Incluido o limite superior ThreadLocalRadom.current().nextInt(min,max + 1)
        return  ThreadLocalRandom.current().nextDouble(limite_inferior,limite_superior );
    }

    public double calcularPI(int N){
        double M = 0;

        for (int i = 0; i < N; i++){
            double  x = this.gerar_numero_aleatorio(-1,1);
            double  y = this.gerar_numero_aleatorio(-1,1);

            if((x * x + y * y) <= 1){
                M +=1;
            }
        }
        double PI_Estimado = 4.0 * M / N;
        return  PI_Estimado;

    }

}
