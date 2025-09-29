import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[8]; // 8 notas anuais
        double[] mediasBimestrais = new double[4]; // 4 médias bimestrais
        double[] mediasSemestrais = new double[2]; // 2 médias semestrais
        double mediaFinal;

        // Recebendo as notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + " (0 a 10): ");
            notas[i] = sc.nextDouble();

            // Garantir que a nota esteja entre 0 e 10
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Nota inválida! Digite novamente a nota " + (i + 1) + ": ");
                notas[i] = sc.nextDouble();
            }
        }

        // Calculando médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Calculando médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calculando média final anual
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibindo resultados
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Bimestre " + (i + 1) + ": " + mediasBimestrais[i]);
        }

        System.out.println("\nMédias Semestrais:");
        for (int i = 0; i < 2; i++) {
            System.out.println("Semestre " + (i + 1) + ": " + mediasSemestrais[i]);
        }

        System.out.println("\nMédia Final Anual: " + mediaFinal);

        sc.close();
    }
}
