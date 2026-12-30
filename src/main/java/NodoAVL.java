/*
 * Clase NodoAVL
 * Clase en el que se generaría el "molde" para crear un nodo de enteros para el árbol AVL. Será este el tipo de nodo para el árbol AVL.
 * @author Ponce Diez Marina Raymundo
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: Los atributos valor, izq, der y altura que serían lo que conformaría un nodo de enteros para el árbol AVL.
 * Métodos usados: los constructores que crearían el nodo, con unicamente el dato y la altura.
 */
public class NodoAVL {
    int altura;
    int valor;
    NodoAVL izq;
    NodoAVL der;
    
    //Constructor para crear Nodo
    public NodoAVL(int d){
        valor=d;
        altura=1;
    }
}
