package ej4.tp4;
import java.util.Scanner;
public class EJ4TP4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de alumnos");
        int alum = scanner.nextInt();
        double[] p2 = new double[alum];
        double p=0;
        for(int i=0; i<alum; i++){
            System.out.println("Ponga la nota del alumno");
            p2[i] = scanner.nextDouble();
            p = p + p2[i];
        }
        double media = p/alum;
        System.out.println("La media es:");
        System.out.println(media);
        System.out.println("Notas mayores a la media:");
        for(int i = 0; i < alum; i++){
            if(p2[i] > media){
                System.out.println(
                    "Alumno " + (i + 1) + ": " + p2[i]
                );
            }
        }
    }
}