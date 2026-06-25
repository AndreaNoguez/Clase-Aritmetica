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

/*FORMA 3 DE HACER UNA SUMA con metodo leer() y metodo mostrar()*/
// import java.util.Scanner;
// public class Aritmetica {
//     //atributos
//     int valor1;
//     int valor2; 
//     int suma;

//     //metodo suma
//     public void sumar(){
//         suma = valor1 + valor2;
//     }

//     //metodo leer
//     public void leer(){
//         Scanner entrada = new Scanner(System.in);
//         System.out.print("Ingresa dato: ");
//         valor1 = entrada.nextInt();
//         System.out.print("Ingresa dato: ");
//         valor2 = entrada.nextInt();
//     }

//     //Metodo mostrar
//     public void mostrar(){
//         System.out.println("La suma es: "+suma);
//     }

//     //metodo principal
//     public static void main(String[] args) {
//         Aritmetica op = new Aritmetica();
//         op.leer();
//         op.sumar();
//         op.mostrar();
//     }
// }

/*AQUI CREO MI CALCULADORA ARITMETICA*/
import java.util.Scanner;
public class Aritmetica{
    //atributos
    double valor1;
    double valor2; 
    double suma; 
    double resta;
    double multiplicacion;
    double division;
    /*METODOS*/
    //METODO LEER()
    public void leer(){
        Scanner entrada = new Scanner(System.in);
        System.out.print("\tIngresa el valor: ");
        valor1 = entrada.nextDouble();
        System.out.print("\tIngresa el valor: ");
        valor2 = entrada.nextDouble();
    }

    //METODO SUMAR
    public void sumar(){
        suma = valor1 + valor2;
    }

    //METODO RESTAR
    public void restar(){
        resta = valor1 - valor2;
    }

    //METODO MULTIPLICAR
    public void multiplicar(){
        multiplicacion = valor1 * valor2;
    }

    //METODO DIVIDIR
    public void dividir(){
        division = valor1 / valor2;
    }

    //METODO MOSTRAR
    public void mostrar(){
        System.out.println("\tLa suma es: "+suma);
        System.out.println("\tLa resta es: "+resta);
        System.out.println("\tLa multiplicacion es: "+multiplicacion);
        System.out.println("\tLa division es: "+division);
    }


    /*MAIN */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opc;
        Aritmetica operacion = new Aritmetica();
        System.out.print("""
                \n\tOperaciones disponibles
                \t1. Suma
                \t2. Resta
                \t3. Multiplicación
                \t4. División
        """);
        System.out.print("\t¿Que operacion deseas realizar, ingresa un numero: ");
        opc = entrada.nextInt();
        switch (opc) {
            case 1:
                operacion.leer();
                operacion.sumar();
                System.out.println("\tLa suma es: "+operacion.suma);
                break;
            case 2:
                operacion.leer();
                operacion.restar();
                System.out.println("\tLa resta es: "+operacion.resta);
                break;
            case 3:
                operacion.leer();
                operacion.multiplicar();
                System.out.println("\tLa multiplicacion es: "+operacion.multiplicacion);
                break;
            case 4:
                operacion.leer();
                operacion.dividir();
                System.out.println("\tLa division es: "+operacion.division);
                break;
            default:
                System.out.println("\tERROR");
                break;
        }
    }
}