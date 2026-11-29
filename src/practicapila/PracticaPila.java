/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicapila;
import java.util.Scanner;

/**
 *
 * @author Emi
 */
public class PracticaPila {

    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);
        Pila pila = new Pila();

        int opcion;
        int dato;

        // Repite el menu hasta seleccionar salir
        do{

            System.out.println("\n       PILA LIFO");
            System.out.println("1. Apilar");
            System.out.println("2. Desapilar");
            System.out.println("3. Consultar tope");
            System.out.println("4. Mostrar pila");
            System.out.println("5. Verificar si esta vacia");
            System.out.println("6. Obtener tamanio");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion=teclado.nextInt();

            try{

                switch(opcion){

                    case 1:

                        // Inserta un dato
                        System.out.print("Ingresa el dato: ");
                        dato=teclado.nextInt();
                        pila.push(dato);
                        System.out.println("Dato agregado correctamente");
                        break;

                    case 2:

                        // Elimina el dato del tope
                        dato=pila.pop();
                        System.out.println("Dato eliminado: "+dato);
                        break;

                    case 3:

                        // Consulta el dato del tope
                        System.out.println("Tope: "+pila.peek());
                        break;

                    case 4:

                        // Muestra los elementos de la pila
                        System.out.println(pila.toString());
                        break;

                    case 5:

                        // Verifica si la pila esta vacia
                        if(pila.estaVacia()){
                            System.out.println("La pila esta vacia");
                        }else{
                            System.out.println("La pila contiene elementos");
                        }
                        break;

                    case 6:

                        // Obtiene la cantidad de elementos
                        System.out.println("Tamanio: "+pila.getTamanio());
                        break;

                    case 0:

                        System.out.println("Programa finalizado");
                        break;

                    default:

                        System.out.println("Opcion incorrecta");
                        break;
                }

            }catch(IllegalStateException e){

                // Muestra el mensaje de error
                System.out.println(e.getMessage());
            }

        }while(opcion!=0);

        teclado.close();
    }
}