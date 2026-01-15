import java.util.Scanner;
public class Circulo {
    public static final double PI = 3.1416;
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa la longitud de tu radio");
        double radio = entrada.nextDouble();
        double area = PI*radio*radio;
        System.out.println("El area del circulo es "+area);
        entrada.close();
    }

        
    }
 
    

