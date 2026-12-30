/*
 * Clase NodoEnteros
 * Clase en el que se generaría el "molde" para crear un nodo de enteros. Será este el tipo de nodo para el heap.
 * @author Ramírez Bartolo Ignacio
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: Los atributos valor, izq, der y NumNodo que serían lo que conformaría un nodo de enteros para el heap.
 * Métodos usados: los constructores que crearían el nodo, con unicamente el dato y su número de nodo o con dos nodos hijos junto al valor y el número de nodo.
 */
public class NodoEnteros {    
    int valor;
    NodoEnteros izq = null;
    NodoEnteros der = null;
    int NumNodo;
    
    public NodoEnteros(){
        izq=der=null;
    }
    public NodoEnteros(int data, int num){
        this(data,null,null,num);
    }
    public NodoEnteros(int data, NodoEnteros lt, NodoEnteros rt, int num){
        valor=data;
        izq = lt;
        der = rt;
        NumNodo=num;
    }   
    
    public void setIzq(NodoEnteros izq) {
        this.izq = izq;
    }
    
    public void setDer(NodoEnteros der) {
        this.der = der;
    }
}
