package ej10.tp4;

public class EJ10TP4 {
    static boolean comprobar(int[]p1, int pa, int n){
    for(int i = 0; i < pa; i++){
        if(p1[i] == n){
            return true;
        }
    }
    return false;
}
    static int[] rellenar(){
    int[] p1 = new int[10];
    int max = 10;
    int min = 0;
    for(int i = 0; i < 10; i++){
        int numero;
        do{
            numero = (int)(Math.random() * (max - min + 1) + min);
        }
        while(comprobar(p1, i, numero));
        p1[i] = numero;
    }
    return p1;
}
    public static void main(String[] args) {
   
        
       int[]p1=rellenar();
       for (int i=0;i<=9;i++){
           System.out.println(p1[i]);
       }
    }
    
}
