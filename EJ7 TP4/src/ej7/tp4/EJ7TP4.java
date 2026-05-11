package ej7.tp4;
public class EJ7TP4 {
    public static void main(String[] args) {
        double []p1= new double[10];
        int i = 0;
        int max=10;
        int min=0;
        for(i=0;i<=9;i++){
            
            p1[i] = (Math.random() * (max - min +1) + min);
         System.out.println(p1[i]);
        }
    }
    
}
