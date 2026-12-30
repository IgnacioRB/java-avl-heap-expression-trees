import java.util.LinkedList;
import java.util.Queue;
/*
 * Clase ArbolAVL
 * Clase en el que se llevarían a cabo los métodos para crear el árbol AVL.
 * @author Ponce Diez Marina Raymundo
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: El nodo raíz que de ahí se empezaría a generar el árbol AVL.
 * Metodos usados: los constructores, los métodos de validación y los métodos para crear el heap.
 */
public class ArbolAVL {
    NodoAVL raiz;
    Boolean duplicado = false;

 /**
 * Metodo buscar
 * Metodo en el que se busca un elemento del árbol AVL.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el dato a buscar.
 */
    public boolean buscar(int dato){
        boolean encontrado=false;
        NodoAVL r = raiz;
	Queue<NodoAVL> queue = new LinkedList<>();
	if(r!=null){
            queue.add(r);
            if(r.valor==dato)
                encontrado=true;
            while(!queue.isEmpty()){
                r = (NodoAVL)queue.poll();
		//visit(r);
		if(r.izq!=null){
                    queue.add(r.izq);
                    if(r.izq.valor==dato)
                        encontrado=true;
                }
		if(r.der!=null){
                    queue.add(r.der);
                    if(r.der.valor==dato)
                        encontrado=true;
                }
            }
	}
        return encontrado;
    }

 /**
 * Metodo insertar
 * Metodo en el que se manda a insertar un dato al árbol AVL.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el dato a insertar.
 */
    public void insertar(int valor){
        raiz=insertarAVL(raiz,valor);
    }

 /**
 * Metodo insertarAVL
 * Metodo en el que se inserta un dato y se realizan las rotaciones en el árbol AVL (de ser el caso).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el dato a insertar.
 */
    public NodoAVL insertarAVL(NodoAVL n,int val){
        if(n == null){  //Cuando es el primer nodo
            return(new NodoAVL(val));
        }
        if(val < n.valor){  //Si el valor es menor
            n.izq=insertarAVL(n.izq,val);
        }else if(val > n.valor){  //Si el valor es mayor
            n.der=insertarAVL(n.der,val);
        }else{  //En caso de que haya 2 nodos con el mismo valor
            System.out.println("Nodo duplicado. Ingrese otro");
            duplicado=true;
        }
        //Actualizando la altura del arbol
        n.altura=1+max(getAltura(n.izq),getAltura(n.der));
        //Obteniendo factor de equilibrio
        int fe=getFE(n);
        //Rotación simple a la derecha
        if(fe > 1 && val < n.izq.valor){
            return rotDer(n);
        }
        //Rotación Simple a la izquierda
        if(fe < -1 && val > n.der.valor){
            return rotIzq(n);
        }
        //Rotación Doble Izq Der
        if(fe > 1 && val > n.izq.valor){
            n.izq=rotIzq(n.izq);
            return rotDer(n);
        }
        //Rotación Doble Der Izq
        if(fe < -1 && val<n.der.valor){
            n.der=rotDer(n.der);
            return rotIzq(n);
        }
        return n;
    }

 /**
 * Metodo eliminar
 * Metodo en el que se manda a eliminar un dato del árbol AVL.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el dato a eliminar.
 */
    public void eliminar(int dato){
        raiz=eliminarAVL(raiz,dato);
    }

 /**
 * Metodo eliminarAVL
 * Metodo en el que se elimina un dato del árbol AVL y se realizan las rotaciones en el árbol AVL (de ser el caso).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el dato a eliminar.
 */
    private NodoAVL eliminarAVL(NodoAVL n,int val){
        //Búsqueda de la clave
        if(n == null)
            return n;
        if(val < n.valor){
            n.izq=eliminarAVL(n.izq,val);
        }else if(val > n.valor){
            n.der=eliminarAVL(n.der,val);
        }else{
            //Se encontró la clave
            //Nodo hoja
            if((n.izq == null) || (n.der == null)){
                NodoAVL temp=null;
                if(temp == n.izq){
                    temp=n.der;
                }else{
                    temp=n.izq;
                }
                //Caso que no tiene hijos
                if(temp==null){
                    n=null;//Se elimina dejándolo en null
                }else{
                    n=temp;//Elimina el valor actual reemplazándolo con su hijo
                }
            }else{
                //Nodo con dos hijos, búsqueda del predecesor
                NodoAVL temp=getNodoValorMax(n.izq);
                n.valor=temp.valor; //Se copia el valor del predecesor
                n.izq=eliminarAVL(n.izq,temp.valor); //Se elimina el predecesor
            }
        }
        //Si solo tiene un nodo
        if(n==null)
            return n;
        //Actualizando altura
        n.altura=max(getAltura(n.izq),getAltura(n.der))+1;
        int fe=getFE(n); //Obteniendo factor de equilibrio
        //Realizando rotaciones
        if(getFE(n.izq) >= 0 && fe > 1){ //Rotación simple derecha
            return rotDer(n);
        }
        if(getFE(n.der) <= 0 && fe < -1){ //Rotación simple izquierda
            return rotIzq(n);
        }
        if(getFE(n.izq) < 0 && fe > 1){ //Rotación Doble Izq Der
            n.izq=rotIzq(n.izq);
            return rotDer(n);
        }
        if(getFE(n.der) > 0 && fe < -1){ //Rotación Doble Der Izq
            n.der=rotDer(n.der);
            return rotIzq(n);
        }
        return n;
    }

 /**
 * Metodo breadthFirst
 * Metodo en el que se imprime el árbol AVL por BFS (Breadth First Search).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoAVL que apunta a la raíz y una cola que almacena los nodos.
 */
    public void breadthFirst(){
        NodoAVL p=raiz;
        Queue queue=new LinkedList<>();
        if(p!=null){
            queue.add(p);
            while(!queue.isEmpty()){
                p=(NodoAVL)queue.poll();
                visit(p);
                if(p.izq!=null)
                    queue.add(p.izq);
                if(p.der!=null)
                    queue.add(p.der);
            }
        }
    }

 /**
 * Metodo visit
 * Metodo en el que se imprime un valor específico que viene del método de BFS.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoAVL de la cola de nodos de BFS.
 */
    public void visit(NodoAVL p){
        System.out.println(p.valor+" ");
    }


 /**
 * Metodo rotDer
 * Metodo en el que se realiza la rotación a la derecha.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que participarán en la rotación a la derecha.
 */
    private NodoAVL rotDer(NodoAVL n){
        NodoAVL nRaiz=n.izq;
        NodoAVL temp=nRaiz.der;
        //Realizando rotación
        nRaiz.der=n;
        n.izq=temp;
        //Actualizando altura
        n.altura=max(getAltura(n.izq),getAltura(n.der))+1;
        nRaiz.altura=max(getAltura(nRaiz.izq),getAltura(nRaiz.der))+1;
        return nRaiz;
    }

 /**
 * Metodo rotIzq
 * Metodo en el que se realiza la rotación a la izquierda.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que participarán en la rotación a la izquierda.
 */
    private NodoAVL rotIzq(NodoAVL n){ //RotaciÃ³n Izquierda
        NodoAVL nRaiz=n.der;
        NodoAVL temp=nRaiz.izq;
        //Realizando rotaciÃ³n
        nRaiz.izq=n;
        n.der=temp;
        //Actualizando altura
        n.altura=max(getAltura(n.izq),getAltura(n.der))+1;
        nRaiz.altura=max(getAltura(nRaiz.izq),getAltura(nRaiz.der))+1;
        return nRaiz;
    }

 /**
 * Metodo getAltura
 * Metodo en el que se consigue la altura de un nodo específico
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el nodo que se le quiere conocer la altura.
 */
    private int getAltura(NodoAVL n){
        if(n == null){
            return 0;
        }
        /*No es necesario recorrer el arbol para concoer la altura del nodo
        debido a que en las rotaciones se incluye la actualización de las alturas respectivas*/
        return n.altura;
    }

 /**
 * Metodo max
 * Metodo en el que se consigue el máximo de dos números
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los datos de los que se quiere saber cuál es el mayor.
 */
    private int max(int a,int b){
        return (a > b) ? a : b;
    }

 /**
 * Metodo getFE
 * Metodo en el que se consigue el factor de equilibrio de un nodo específico
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el nodo que se le quiere conocer el factor de equilibrio.
 */
    private int getFE(NodoAVL n){
        if(n == null){
            return 0;
        }
        return getAltura(n.izq) - getAltura(n.der);
    }

 /**
 * Metodo getNodoValorMax
 * Metodo en el que se consigue el nodo con el valor máximo, cuando se hace la eliminación.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el nodo que se le quiere conocer el valor máximo.
 */
    private NodoAVL getNodoValorMax(NodoAVL n){
        NodoAVL a=n;
        while(a.der != null){
            a=a.der;
        }
        return a;
    }
}