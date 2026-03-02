import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Exercicio1 {
    public static void main(String[] args) {
        final int N = 30;

        int rm[] = new int[N];
        double nota1[] =new double[N];
        double nota2[] = new double[N];

        Scanner le = new Scanner(System.in);
        int n=0;
        System.out.print("Informe o RM do aluno (negativo para encerrar): ");
        int rmLido = le.nextInt();
        while (n<N && rmLido>0){
            rm[n] = rmLido;
            System.out.print("Nota1: ");
            nota1[n] = le.nextDouble();
            System.out.print("Nota2: ");
            nota2[n] = le.nextDouble();
            n++;
            System.out.print("Informe o RM do aluno (negativo para encerrar): ");
            rmLido = le.nextInt();
        }

        double media[] = new double[n];
        for (int i = 0; i < n; i++) {
            media[i] = (nota1[i]+nota2[i]) / 2;
            System.out.println("RM: "+rm[i]+ "\t media: "+media[i]);
        }
        int aprovados[] = new int[n];
        int nAp = 0;
        for (int i = 0; i < n ; i++) {
            if (media[i]>=6) {
                aprovados[nAp] = rm[i];
                nAp++;
            }
        }
        System.out.println("\n **** Alunos aprovados ****");
        for (int i = 0; i <nAp ; i++) {
            System.out.println(aprovados[i]);

        }

    }
}