import java.util.Scanner;

public class Exercicio2 {
    static final int N = 30;
    public static void main(String[] args) {
        final int N = 30;

        int rm[] = new int[N];
        double nota1[] =new double[N];
        double nota2[] = new double[N];

       int n = entradaDados(rm, nota1, nota2);
        for (int i = 0; i < n ; i++) {
            System.out.println("RM: "+rm[i]);

        }
        double medias [] = new double[n];

        calculaMedia(nota1, nota2, n, medias);
        for (int i = 0; i < n; i++) {
            System.out.println("RM: "+rm[i]+ "\t média: "+medias[i]);
        }
        int [] aprovados = new int[n];

        int nAp = geraListaAprovados(n, medias, aprovados, rm);



        System.out.println("ALUNOS APROVADOS:");
        for (int i = 0; i < nAp; i++) {
            System.out.println(aprovados[i]);
        }


    }
    public static int entradaDados(int rm[], double nota1[], double nota2[]){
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
        return n;
    }

    public static void calculaMedia(double nota1[], double nota2[], int n, double medias[]){

        for (int i = 0; i < n; i++) {
            medias[i] = (nota1[i] + nota2[i])/2;
        }
    }

    public static int geraListaAprovados(int n, double medias[],int aprovados[], int rm[]){
        int nAp=0;
        for (int i = 0; i < n; i++) {
            if (medias[i]>=6){
                aprovados[nAp]=rm[i];
                nAp++;
            }
        }
        return nAp;
    }
}