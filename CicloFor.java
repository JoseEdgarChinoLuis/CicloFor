import java.util.Scanner;
public class CicloFor{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float  numero, resultado;
        System.out.println("ingresa un numero del 1 al 10: ");
        numero = sc.nextFloat();



        //ciclo for 
        for(int i = 1; i <= 10; i++){
            resultado = numero * i; 
            System.out.println("El resultado es: ");
        }
    }

}
