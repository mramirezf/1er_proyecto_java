import java.sql.SQLOutput;
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nombreCliente = "Tony Stark";
        String tipoCuenta = "Corriente";
        double saldo = 1599.99;
        int opcion = 0;
        String menu = """ 
                ** Escriba el numero de la opcion deseada **
                1 - Consultar saldo
                2 - Retirar
                3 - Depositar
                9 - Salir """;

        System.out.println("**************************");
        System.out.println("\nNombre del cliente: " + nombreCliente);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println("Saldo disponible: " + saldo);
        System.out.println("\n**************************");

        while (opcion != 9) {
            System.out.println(menu);
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("El saldo actualizado es : " + saldo + "$");
                    break;
                case 2:
                    System.out.println("¿Cual es el monto que deseas retirar?  ");
                    double retiro = teclado.nextDouble();
                    if (retiro > saldo) {
                        System.out.println("Su saldo es insuficiente");
                    } else {
                        saldo = saldo - retiro;
                        System.out.println("Su saldo es : " + saldo + "$");
                    }
                    break;
                case 3 :
                    System.out.println("¿Cual es el monto que deseas depositar?");
                    double deposito = teclado.nextDouble();
                    saldo = saldo+deposito;
                    System.out.println("Su saldo es " + saldo + "$");
                    break;
                case 9 :
                    System.out.println("Saliendo del programa, Gracias por preferir nuestros servicios");
                    break;
                default:
                    System.out.println("Opcion ingresada no es valida");
                    break;

            }

        }
    }
}









