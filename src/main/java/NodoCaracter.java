/*
 * Clase NodoCaracter
 * Clase en el que se generaría el "molde" para crear un nodo de caracteres. Será este el tipo de nodo para el árbol de expresión aritmética.
 * @author Argueta Bravo Angel Jacob
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: Los atributos valor, izq, der que serían lo que conformaría un nodo de caracteres
 * Métodos usados: los constructores que crearían el nodo, con unicamente el dato o con dos nodos hijos junto al valor.
 */
public class NodoCaracter {
    
    String valor;
    NodoCaracter izq = null;
    NodoCaracter der = null;
    
    public NodoCaracter(){
        izq=der=null;
    }
    public NodoCaracter(String data){
        this(data,null,null);
    }
    public NodoCaracter(String data, NodoCaracter lt, NodoCaracter rt){
        valor=data;
        izq = lt;
        der = rt;
    }   
    
    public void setIzq(NodoCaracter izq) {
        this.izq = izq;
    }
    
    public void setDer(NodoCaracter der) {
        this.der = der;
    }
    
}
