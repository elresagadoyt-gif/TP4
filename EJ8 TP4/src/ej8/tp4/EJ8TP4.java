package ej8.tp4;

import java.util.Scanner;

public class EJ8TP4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] p1 = new double[4];
        String[] p2 = new String[4];
        double sm;
        String nsm;
        System.out.println("Ponga su Nombre");
        p2[0] = scanner.nextLine();
        System.out.println("Ponga su sueldo");
        p1[0] = scanner.nextDouble();
        scanner.nextLine();
        sm = p1[0];
        nsm = p2[0];
        for (int i = 1; i <= 3; i++) {
            System.out.println("Ponga su Nombre");
            p2[i] = scanner.nextLine();
            System.out.println("Ponga su sueldo");
            p1[i] = scanner.nextDouble();
            scanner.nextLine();
            if (p1[i] > sm) {
                sm = p1[i];
                nsm = p2[i];
            }
    }
           System.out.println("Empleado con mayor sueldo:");
        System.out.println(nsm);

        System.out.println("Sueldo:");
        System.out.println(sm);
}
}