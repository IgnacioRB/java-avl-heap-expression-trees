import java.util.LinkedList;
import java.util.Queue;
/*
 * Clase Heap
 * Clase en el que se llevarían a cabo los métodos para crear el heap.
 * @author Ramírez Bartolo Ignacio
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: El nodo raíz que de ahí se empezaría a generar el heap.
 * Metodos usados: los constructores, los métodos de validación y los métodos para crear el heap.
 */
public class Heap {
    NodoEnteros root;

    public Heap() {
        root = null;
    }

    public Heap(int val) {
        root = new NodoEnteros(val, 0);
    }

    public Heap(NodoEnteros root) {
        this.root = root;
    }

 /**
 * Metodo add
 * Metodo en el que se le agregan los nodos en el Heap y realizan los intercambios (de ser necesario).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el residuo para saber que hijo es, los nodos que van a apuntar como padre e hijo.
 */
    public void add(NodoEnteros padre, NodoEnteros hijo, int lado) {
        int i = 0, largo, residuo = lado % 2, IMT, IMTP;
        NodoEnteros ApuntHijo, ApuntPadre;
        if (root == null) {
            root = hijo;
        } else if (residuo == 0) {
            padre.der = hijo;
            if (hijo.valor > padre.valor) {
                while (hijo.valor > padre.valor) {
                    hijo=Intercambio(padre, hijo);
                    if(hijo!=root){
                        padre = buscarNodoPadre(hijo.valor, hijo.NumNodo);
                    }
                }
            }
        } else {
            padre.izq = hijo;
            if (hijo.valor > padre.valor) {
                while (hijo.valor > padre.valor) {
                    hijo=Intercambio(padre, hijo);
                    if(hijo!=root){
                        padre = buscarNodoPadre(hijo.valor, hijo.NumNodo);
                    }
                }
            }
        }
    }

 /**
 * Metodo Intercambio
 * Metodo en el que se realizan los intercambios de nodo padre e hijo para el método de inserción.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que van a apuntar como padre e hijo.
 */
    public NodoEnteros Intercambio(NodoEnteros padre, NodoEnteros hijo){
        NodoEnteros ApuntHijo, ApuntPadre;
        int IMT = hijo.valor;
        hijo.valor = padre.valor;
        padre.valor = IMT;
        ApuntHijo=padre;
        return ApuntHijo;
    }

 /**
 * Metodo buscarNodoPadre
 * Metodo en el que se busca el nodo padre de un nodo hijo en específico.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que van a apuntar como padre e hijo.
 */
    public NodoEnteros buscarNodoPadre(int dato, int hijo) {
        NodoEnteros aux = root, padre = root;
        int HI = 0, residuo = hijo, residuo2;
        if (residuo % 2 != 0) {
            residuo2 = hijo / 2;
        } else {
            residuo2 = (hijo / 2) - 1;
        }
        padre = breadthFristSinImpresion(residuo2);
        return padre;
    }

 /**
 * Metodo eliminarRaíz
 * Metodo en el que se procede a eliminar la raíz y realizar los intercambios (de ser necesario).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que van a apuntar como padre e hijo, el último nodo que intercambiará su valor con el de la raíz.
 */
    public void eliminarRaiz() {
        NodoEnteros hijo, padre;
        Boolean encontrado=false;
        if(root.izq==null&&root.der==null){
            root=null;
            return;
        }
        hijo=breadthFristParaUltimoNodo();
        IntercambioEliminacion(root, hijo);
        padre=root;
        while(padre.izq!=null||padre.der!=null){
            if(padre.der==null&&padre.valor<padre.izq.valor){
                padre=IntercambioEl(padre, padre.izq);
            }
            else if(padre.izq==null&&padre.valor<padre.der.valor){
                padre=IntercambioEl(padre, padre.der);
            }
            else if(padre.izq!=null&&padre.der!=null&&padre.valor<padre.izq.valor&&padre.izq.valor>padre.der.valor){
                padre=IntercambioEl(padre, padre.izq);
            }
            else if(padre.izq!=null&&padre.der!=null&&padre.valor<padre.der.valor&&padre.izq.valor<padre.der.valor){
                padre=IntercambioEl(padre, padre.der);
            }
            if(padre.izq!=null&&padre.der!=null&&padre.valor>padre.izq.valor&&padre.valor>padre.der.valor)
                return;
            if(padre.izq!=null&&padre.der==null&&padre.valor>padre.izq.valor)
                return;
            if(padre.izq==null&&padre.der!=null&&padre.valor>padre.der.valor)
                return;
        }
    }

 /**
 * Metodo IntercambioE1
 * Metodo en el que se realizan los intercambios de nodo padre e hijo para el método de eliminación.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: los nodos que van a apuntar como padre e hijo.
 */
    public NodoEnteros IntercambioEl(NodoEnteros padre, NodoEnteros hijo){
        NodoEnteros ApuntHijo, ApuntPadre;
        int IMT = hijo.valor;
        hijo.valor = padre.valor;
        padre.valor = IMT;
        ApuntPadre=hijo;
        return ApuntPadre;
    }

 /**
 * Metodo IntercambioEliminacion
 * Metodo en el que se realizan los intercambios de nodo raíz y el último nodo del heap.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el nodo raíz y el ultimo nodo del heap.
 */
    public void IntercambioEliminacion(NodoEnteros padre, NodoEnteros hijo){
        NodoEnteros ApuntHijo, ApuntPadre;
        int residuo, IMT = hijo.valor;
        hijo.valor = padre.valor;
        padre.valor = IMT;
        residuo=hijo.NumNodo%2;
        padre = buscarNodoPadre(hijo.valor, hijo.NumNodo);
        if(residuo==0){
            padre.der=null;
        }else if(residuo!=0)
            padre.izq=null;
    }

 /**
 * Metodo breadthFirst
 * Metodo en el que se imprime el heap por BFS (Breadth First Search).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoEnteros que apunta a la raíz y una cola que almacena los nodos.
 */
    public void breadthFrist() {
        NodoEnteros r = root;
        Queue<NodoEnteros> queue = new LinkedList<>();
        if (r != null) {
            queue.add(r);
            while (!queue.isEmpty()) {
                r = (NodoEnteros) queue.poll();
                visit(r);
                if (r.izq != null) {
                    queue.add(r.izq);
                }
                if (r.der != null) {
                    queue.add(r.der);
                }
            }
        }
    }

 /**
 * Metodo visit
 * Metodo en el que se imprime un valor específico que viene del método de BFS.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoEnteros de la cola de nodos de BFS.
 */
    protected void visit(NodoEnteros n) {
        System.out.println(n.valor + " ");
    }

 /**
 * Metodo breadthFristSinImpresion
 * Metodo en el que se conseguiría un nodo específico con ayuda del método de BFS.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoEnteros de la pila de nodos de BFS.
 */
    public NodoEnteros breadthFristSinImpresion(int residuo) {
        NodoEnteros r = root;
        Queue<NodoEnteros> queue = new LinkedList<>();
        if (r != null) {
            queue.add(r);
            if (r.NumNodo == residuo) {
                return r;
            }
            while (!queue.isEmpty()) {
                r = (NodoEnteros) queue.poll();
                //visit(r);
                if (r.izq != null) {
                    queue.add(r.izq);
                    if (r.izq.NumNodo == residuo) {
                        return r.izq;
                    }
                }
                if (r.der != null) {
                    queue.add(r.der);
                    if (r.der.NumNodo == residuo) {
                        return r.der;
                    }
                }
            }
        }
        return r;
    }

 /**
 * Metodo breadthFristParaUltimoNodo
 * Metodo en el que se conseguiría el último nodo del heap con ayuda del método de BFS.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: una pila de nodoEnteros de BFS.
 */
    public NodoEnteros breadthFristParaUltimoNodo() {
        NodoEnteros r = root;
        Queue<NodoEnteros> queue = new LinkedList<>();
        LinkedList<NodoEnteros> queue2 = new LinkedList<>();
        if (r != null) {
            queue.add(r);
            queue2.add(r);
            while (!queue.isEmpty()) {
                r = (NodoEnteros) queue.poll();
                //visit(r);
                if (r.izq != null) {
                    queue.add(r.izq);
                    queue2.add(r.izq);
                }
                if (r.der != null) {
                    queue.add(r.der);
                    queue2.add(r.der);
                }
            }
        }
        return queue2.getLast();
    }
}
