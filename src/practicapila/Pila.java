/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicapila;

/**
 *
 * @author Emi
 */
public class Pila {
    private int tamanio;
    private Nodo tope;

    public Pila(){
        tamanio=0;
        tope=null;
    }

    // Verifica si la pila esta vacia
    public boolean estaVacia(){
        return tope == null;
    }

    // Obtiene la cantidad de elementos de la pila
    public int getTamanio(){
        return tamanio;
    }

    // Muestra los elementos de la pila
    public String toString(){
        String res="";
        Nodo aux=tope;
        while(aux!=null){
            res+="["+aux.getDato()+"]->";
            aux=aux.getSiguiente();
        }
        res+="null";
        return res;
    }

    // Inserta un dato en el tope de la pila
    public void push(int valor){
        Nodo nuevo = new Nodo(valor);

        nuevo.setSiguiente(tope);
        tope=nuevo;

        tamanio++;
    }

    // Elimina el primer dato de la pila
    public int pop(){
        if(estaVacia()){
            throw new IllegalStateException("No se puede eliminar con la pila vacia");
        }

        int dato=tope.getDato();

        // Mueve el tope al siguiente nodo
        tope=tope.getSiguiente();

        tamanio--;
        return dato;
    }

    // Obtiene el dato del tope sin eliminarlo
    public int peek(){
        if(estaVacia()){
            throw new IllegalStateException("La pila esta vacia");
        }

        return tope.getDato();
    }
}