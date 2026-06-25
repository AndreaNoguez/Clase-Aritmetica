/*FORMA UNO DE HACER UNA SUMA dandole los valores en el main, sin pedirlos al usuario*/
// public class Aritmetica{    
//     //metodo para sumar
//     public double sumar(double a, double b){
//         double suma = a + b;
//         return suma;
//     }

//     /*menu principal*/
//     public static void main(String[] args) {
//         Aritmetica op1 = new Aritmetica();
//         System.out.println("La suma es: " +op1.sumar(5,2));
//     }
// }


/*FORMA DOS DE HACER UNA SUMA pidiendo los datos desde el main*/
// import java.util.Scanner;
// public class Aritmetica {
//     //atributos
//     int valor1;
//     int valor2; 
//     int suma;

//     //metodo suma
//     public int suma(int a, int b){
//         int suma = a + b;
//         return suma;
//     }
    
//     //menu principal
//     public static void main(String[] args) {
//         Scanner entrada = new Scanner(System.in);
//         Aritmetica op1 = new Aritmetica();
//         int a, b;
//         System.out.print("Ingresa el valor 1: ");
//         a = entrada.nextInt();
//         System.out.print("Ingresa el valor 2: ");
//         b = entrada.nextInt();
//         System.out.println("La suma es: "+op1.suma(a, b));
//     }
// }

/*FORMA 3 DE HACER UNA SUMA con metodo leer()*/
import java.util.Scanner;
public class Aritmetica {
    //atributos
    int valor1;
    int valor2; 
    int suma;

    //metodo suma
    public void sumar(){
        suma = valor1 + valor2;
    }

    //metodo leer
    public void leer(){
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa dato: ");
        valor1 = entrada.nextInt();
        System.out.print("Ingresa dato: ");
        valor2 = entrada.nextInt();
    }

    //Metodo mostrar
    public void mostrar(){
        System.out.println("La suma es: "+suma);
    }

    //metodo principal
    public static void main(String[] args) {
        Aritmetica op = new Aritmetica();
        op.leer();
        op.sumar();
        op.mostrar();
    }
}