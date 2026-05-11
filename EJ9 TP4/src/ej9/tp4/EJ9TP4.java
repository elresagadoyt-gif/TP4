package ej9.tp4;
import java.util.Scanner;
public class EJ9TP4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean[] p= new boolean[10];
        int cp = 0;
        int cd = 0;
        for (int i = 0; i < p.length; i++) {
            System.out.println("Alumno " + (i + 1) + " pago? (true/false)");
            p[i] = scanner.nextBoolean();
            if (p[i] == true) {
                cp++;
            } else {
                cd++;
            }
        }
        double pc = (cp * 100.0) / p.length;
        System.out.println("Resumen");
        System.out.println("Cantidad de pagos: " + cp);
        System.out.println("Cantidad de deudores: " + cd);
        System.out.println("Porcentaje de cobranza: " + pc + "%");
    }
    
}
