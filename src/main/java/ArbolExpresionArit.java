import java.util.*;
/*
 * Clase ArbolExpresionArit
 * Clase en el que se llevarían a cabo los métodos para crear el árbol de expresión aritmética.
 * @author Argueta Bravo Angel Jacob
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: El nodo raíz y la lista postOrden para usarlo en la notación polaca inversa.
 * Metodos usados: los constructores, los métodos de validación y los métodos para crear el árbol.
 */
public class ArbolExpresionArit {
    public NodoCaracter root;
    LinkedList<String> postOrden = new LinkedList<String>();

    public ArbolExpresionArit() {
        root = null;
    }

    public ArbolExpresionArit(String val) {
        root = new NodoCaracter(val);
    }

    public ArbolExpresionArit(NodoCaracter root) {
        this.root = root;
    }

 /**
 * Metodo Parentesis
 * Metodo en el que se verifica que sí esten igualados el mismo número de parentesis izquierdos y derechos.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes:  las pilas que almacenarían los parentesis
 */
    public static boolean Parentesis(LinkedList<String> expresion){
        Stack<String> parIzq = new Stack <String>();
        Stack<String> parDer = new Stack <String>();
        parIzq.clear();
        parDer.clear();
        int i=0;
        String letra="";
        for(i=0; i<expresion.size(); i++){
            letra=expresion.get(i);
            if(letra.equalsIgnoreCase("(")){
                parIzq.add(letra);
            }
            if(letra.equalsIgnoreCase(")")){
                parDer.add(letra);
            }
            if(!letra.equals("(") && !letra.equals(")") && !EsNumero(letra) && !EsOperador(letra) &&!letra.equals(".")){
                System.out.println("Hay un caracter que no puede corresponder a la expresión algebraica. Ingrese una expresión correcta");
                return false;
            }
        }
        if(parIzq.isEmpty()&&parDer.isEmpty())
            return true;
        if(parIzq.size()==parDer.size())
            return true;
        else
            return false;
    }

 /**
 * Metodo CraerArbolParte1
 * Metodo en el que se conseguría la expresión postfija para que se pueda construir el árbol
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes:  las pilas que tendrían los operadores, parentesis y números.
 */
    public Stack CrearArbolParte1(LinkedList<String> expresion){
        Stack<String> Pila = new Stack <String>();
        Stack<String> Final = new Stack <String>();
        int i=0;
        String letra="", elemento;
        for(i=0; i<expresion.size(); i++){
            letra=expresion.get(i);
            if(EsNumero(letra))
                Final.add(letra);
            else if(letra.equals("(")){
                Pila.add(letra);
            }else if(letra.equals(")")){
                while(!Pila.empty() && !Pila.peek().equals("(")){
                    elemento=Pila.pop();
                    Final.add(elemento);
                }
                if(Pila.peek().equals("(")){
                    elemento=Pila.pop();
                    elemento="";
                }
            }else if(EsOperador(letra)){
                    while(!Pila.empty()&&EsOperador(Pila.peek())&&Importancia(Pila.peek())>=Importancia(letra)){
                        elemento=Pila.pop();
                        Final.add(elemento);
                    }
                    Pila.add(letra);
            }
        }
        while(!Pila.empty()){
            elemento=Pila.pop();
            Final.add(elemento);
        }
        return Final;
    }

 /**
 * Metodo CraerArbolParte2
 * Metodo en el que se usaría la expresión postfija de la infija para construir el árbol
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes:  las pilas que los operadores, parentesis y números, y la pila de nodos para construir el árbol.
 */
    public NodoCaracter CrearArbolParte2(LinkedList<String> expresion, ArbolExpresionArit arbolEx){
        Stack<NodoCaracter> Pila = new Stack <NodoCaracter>();
        String elemento;
        NodoCaracter n2, n1, e=null;
        while(!expresion.isEmpty()){
            elemento=expresion.pollFirst();
            NodoCaracter m = new NodoCaracter(elemento);
            if(EsNumero(elemento))
                Pila.add(m);
            else if(EsOperador(elemento)){
                if(Pila.size()>=2){
                    n2 = Pila.pop();
                    n1 = Pila.pop();
                    NodoCaracter n = new NodoCaracter(elemento, n1, n2);
                    Pila.add(n);
                    e=n;
                }
            }
        }
        return e;
    }

 /**
 * Metodo EsOperador
 * Metodo en el que se comprobaría si un caracter es operador
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el string que tendrá un caracter de la expresión.
 */
    public static boolean EsOperador(String letra){
        if(letra.equalsIgnoreCase("+"))
            return true;
        else if(letra.equalsIgnoreCase("-"))
            return true;
        else if(letra.equalsIgnoreCase("*") || letra.equalsIgnoreCase("x"))
            return true;
        else if(letra.equalsIgnoreCase("/"))
            return true;
        else if(letra.equalsIgnoreCase("^"))
            return true;
        else if(letra.equalsIgnoreCase("%"))
            return true;
        else
            return false;
    }

 /**
 * Metodo EsNumero
 * Metodo en el que se comprobaría si un caracter es un número
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el string que tendrá un caracter de la expresión.
 */
    public static boolean EsNumero(String letra){
        boolean encontrado=false;
        try{
            Float.parseFloat(letra);
            encontrado=true;
        }catch(NumberFormatException exception){
            encontrado=false;
        }
        return encontrado;
    }

 /**
 * Metodo Importancia
 * Metodo en el que se sabría la importancia de jerarquía de un operador.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el string que tendrá un operador de la expresión.
 */
    public static int Importancia(String letra){
        if(letra.equalsIgnoreCase(")"))
            return 0;
        else if(letra.equalsIgnoreCase("+"))
            return 1;
        else if(letra.equalsIgnoreCase("-"))
            return 2;
        else if(letra.equalsIgnoreCase("*"))
            return 3;
        else if(letra.equalsIgnoreCase("x"))
            return 3;
        else if(letra.equalsIgnoreCase("/"))
            return 4;
        else if(letra.equalsIgnoreCase("%"))
            return 5;
        else if(letra.equalsIgnoreCase("^"))
            return 6;
        else if(letra.equalsIgnoreCase("("))
            return 7;
        else
            return -1;
    }

 /**
 * Metodo breadthFirst
 * Metodo en el que se imprime el árbol de expresión aritmética por BFS (Breadth First Search).
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: un NodoCaracter que apunta a la raíz y una cola que almacena los nodos.
 */
    public void breadthFirst() {
        NodoCaracter r = root;
        Queue<NodoCaracter> queue = new LinkedList<>();
        if (r != null) {
            queue.add(r);
            while (!queue.isEmpty()) {
                r = (NodoCaracter) queue.poll();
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
 * Variables importantes: un NodoCaracter de la cola de nodos de BFS.
 */
    protected void visit(NodoCaracter n) {
        System.out.println(n.valor + " ");
    }

 /**
 * Metodo postOrden
 * Metodo en el que se imprime la notación postorden del árbol de expresión aritmética.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: la raíz que es donde se comenzaría a recorrer el árbol..
 */
    public void postOrden(NodoCaracter n){
        if(n!=null){
            postOrden(n.izq);
            postOrden(n.der);
            //visit(n);
            postOrden.add(n.valor);
        }
    }

 /**
 * Método notacionPolacaInversa
 * Método en el que se imprime el resultado final de la expresión aritmética.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: una pila para almacenar el resultado de la lista que trae la notación postorden.
 */
    public String notacionPolacaInversa(){
        Stack<String> resultado = new Stack <String>();
        String elemento, n1, n2, operado="";
        while(!postOrden.isEmpty()){
            elemento=postOrden.pollFirst();
            if(EsOperador(elemento)){
                if(resultado.size()>=2){
                    n2 = resultado.pop();
                    n1 = resultado.pop();
                    operado=Operacion(n1, elemento, n2);
                    resultado.add(operado);
                }
            }else
                resultado.add(elemento);
        }
        return operado;
    }

 /**
 * Metodo Operacion
 * Metodo en el que se realiza la operación de la expresión.
 * Fecha de entrega: 05/diciembre/2021
 * Variables importantes: el operador con sus dos operandos.
 */
    public String Operacion(String primer, String operador, String segundo){
        float uno=Float.valueOf(primer);
        float dos=Float.valueOf(segundo);
        float resultado=0;
        if(operador.equals("+")){
            resultado=uno+dos;
            return String.valueOf(resultado);
        }else if(operador.equals("-")){
            resultado=uno-dos;
            return String.valueOf(resultado);
        }else if(operador.equals("*") || operador.equals("x")){
            resultado=uno*dos;
            return String.valueOf(resultado);
        }else if(operador.equals("/")){
            resultado=uno/dos;
            return String.valueOf(resultado);
        }else if(operador.equals("%")){
            resultado=uno%dos;
            return String.valueOf(resultado);
        }else if(operador.equals("^")){
            resultado=(float)Math.pow(Double.valueOf(uno), Double.valueOf(dos));
            return String.valueOf(resultado);
        }
        return "";
    }
}
