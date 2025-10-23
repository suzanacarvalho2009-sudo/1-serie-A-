import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[]args) {
        Scanner input = new Scanner (System.in);

        double[] notas = new double[8];
        double media1Bim, media2Bim, media3Bim, media4Bim;
        double media1Sem, media2Sem, mediaFinal;


        System.out.println("=== SISTEMA ESCOLAR ===");
        for (int i = 0; i <8; i++) {
            System.out.print("digite a "+ (i + 1) + " nota: ");
            notas[1] = input.nextDouble();
         }


        media1Bim = (notas[0] + notas[1]) /2;
        media2Bim = (notas[2] + notas[3]) /2;
        media3Bim = (notas[4] + notas[5]) /2;
        media4Bim = (notas[6] + notas[7]) /2;


        media1Sem = (media1Bim + media2Bim) / 2;
        media2Sem = (media3Bim + media2Bim) / 2;


        mediaFinal = (media1Sem + media2Sem) / 2;


        System.out.prinln("\n=== RESULTADOS ===");
        System.out.printf("1º Bimestre: %.1f\n", media1Bim);
        System.out.printf("2º Bimestre: %.1f\n", media2Bim);
        System.out.printf("1º Semestre: %.1f\n", media1Sem);
        System.out.println("_ _ _ _ _ _ _");
        System.out.printf("3º Bimestre: %.1f\n", media3Bim);
        System.out.printf("4º Bimestre: %.1f\n", media4Bim);
        System.out.printf("2º Semestre: %.1f\n", media2Sem);
        System.out.println("_ _ _ _ _ _ _");
        System.out.printf("Media Final: %.1f\n", mediaFinal);

        input.close();
    }       
}

    