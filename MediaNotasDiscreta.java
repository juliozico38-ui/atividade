import java.util.Scanner;
import java.text.DecimalFormat;

public class MediaNotasDiscreta {
    // arredonda para o passo desejado (ex: 0.5)
    private static double discretize(double value, double step) {
        return Math.round(value / step) * step;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#0.0"); // 1 casa decimal
        double[] notas = new double[8];
        double step = 0.5; // passo de discretização (metade de ponto)

        // Receber as 8 notas com validação (0 a 10) e discretizar
        for (int i = 0; i < 8; i++) {
            while (true) {
                System.out.print("Digite a nota " + (i + 1) + " (0 a 10): ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Entrada inválida! Digite um número.");
                    sc.next(); // descart
                    continue;
                }
                double entrada = sc.nextDouble();
                if (entrada >= 0 && entrada <= 10) {
                    notas[i] = discretize(entrada, step); // discretiza e armazena
                    break;
                } else {
                    System.out.println("Nota inválida! Digite novamente (0 a 10).");
                }
            }
        }

        // Calcular médias bimestrais (cada 2 notas) usando notas discretizadas
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2.0;
            mediasBimestrais[i] = discretize(mediasBimestrais[i], step); // opcional: discretizar médias também
        }

        // Calcular médias semestrais (cada 2 bimestres)
        double[] mediasSemestrais = new double[2];
        for (int i = 0; i < 2; i++) {
            mediasSemestrais[i] = (mediasBimestrais[i * 2] + mediasBimestrais[i * 2 + 1]) / 2.0;
            mediasSemestrais[i] = discretize(mediasSemestrais[i], step);
        }

        // Calcular média final (média das semestrais)
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2.0;
        mediaFinal = discretize(mediaFinal, step);

        // Mostrar resultados (não mostra as 8 notas para manter discrição)
        System.out.println("\n--- Resultados (valores discretizados, exibidos com 1 casa decimal) ---");
        System.out.println("Médias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Bimestre " + (i + 1) + ": " + df.format(mediasBimestrais[i]));
        }

        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
            System.out.println("Semestre " + (i + 1) + ": " + df.format(mediasSemestrais[i]));
        }

        System.out.println("\nMédia Final: " + df.format(mediaFinal));
        sc.close();
    }
}
