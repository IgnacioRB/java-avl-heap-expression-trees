import java.util.*;
/*
 * Clase principal
 * Clase en el que se llevaría a cabo el menú y la elección del usuario para elegir el algoritmo
 * @author Ramírez Bartolo Ignacio
 * @version 0.1
 * Fecha de entrega: 05/nov/2021
 * Variables importantes: los atributos que se encargaran de crear los árboles y los que tengan los datos más importantes como la expresión algebraica
 * Metodos usados: main: se realizaría la elección del usuario para cada álgoritmo que elija.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean encontrado = false, esDigito, AEA = false, unaVez = false;
        String digito, expresion, resultadofinal, resultado = "";
        int i, j, v, dato, count = 0, opcion1, opcion2, creado = 0, lado, creado2 = 0, creado3 = 0, nod, grado, auxparahijos, hijo = 0, opcionAEA = 0;
        Heap heap = new Heap();
        ArbolExpresionArit arbolEx = new ArbolExpresionArit();
        ArbolAVL arbolAVL = new ArbolAVL();
        LinkedList<String> expresionlista = new LinkedList<String>();
        LinkedList<String> expresionpostlista = new LinkedList<String>();
        Stack<String> expPO = new Stack<String>();
        NodoCaracter raiz;
        do {
            System.out.println("MENÚ DE USUARIO DE ÁRBOLES");
            System.out.println("¿Que tipo de árbol quiere entrar?\n1.- Árbol AVL\n2.- Heap\n3.- Árbol de expresión aritmética\n4.- Salir");
            opcion1 = sc.nextInt();
            switch (opcion1) {
                case 1:
                    System.out.println("Usted eligió Árbol AVL");
                    do {
                        System.out.println("MENÚ DE USUARIO DE ÁRBOL AVL");
                        System.out.println("¿Que acción quiere realizar? (Ingrese el número que se especifica)\n"
                                + "1.- Agregar clave\n2.- Buscar un valor\n3.- Eliminar clave\n4.- Mostrar árbol\n5.- Salir");
                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                System.out.println("Usted eligió agregar clave en el árbol AVL");
                                System.out.println("Escriba el valor a ingresar en el arbol:");
                                int valor = sc.nextInt();
                                sc.nextLine();
                                arbolAVL.insertar(valor);
                                if (arbolAVL.duplicado == false) {
                                    System.out.println("Se acaba de agregar el valor (" + valor + ") al árbol AVL");
                                } else {
                                    arbolAVL.duplicado = false;
                                }
                                break;
                            case 2:
                                System.out.println("Usted eligió buscar una clave en el árbol AVL");
                                if (arbolAVL.raiz != null) {
                                    System.out.println("Escriba el valor a buscar:");
                                    int val = sc.nextInt();
                                    sc.nextLine();
                                    encontrado = arbolAVL.buscar(val);
                                    System.out.print("¿La clave está en el árbol AVL? ");
                                    if (encontrado == true) {
                                        System.out.println("Sí");
                                    } else {
                                        System.out.println("No");
                                    }
                                } else {
                                    System.out.println("El árbol AVL está vacío. Ingrese un elemento para comenzar a buscar claves en el árbol AVL");
                                }
                                break;
                            case 3:
                                System.out.println("Usted eligió eliminar una clave en el árbol AVL");
                                if (arbolAVL.raiz != null) {
                                    System.out.println("Escriba el valor a eliminar:");
                                    v = sc.nextInt();
                                    encontrado = arbolAVL.buscar(v);
                                    if (encontrado) {
                                        arbolAVL.eliminar(v);
                                        System.out.println("La clave " + v + " acaba de ser eliminada");
                                    } else {
                                        System.out.println("El elemento que ingresó no está en el árbol AVL. Ingrese uno que sí esté");
                                    }
                                } else {
                                    System.out.println("El árbol AVL está vacío. Ingrese un elemento para comenzar a eliminar datos en el árbol AVL");
                                }
                                break;
                            case 4:
                                System.out.println("Usted eligió mostrar el árbol AVL por BFS");
                                if (arbolAVL.raiz != null) {
                                    System.out.println("Mostrando arbol AVL en BFS...");
                                    arbolAVL.breadthFirst();
                                } else {
                                    System.out.println("No hay nodos en el árbol AVL. Ingrese una clave para poder imprimir el árbol AVL.");
                                }
                                break;
                            case 5:
                                System.out.println("Ok, se procede a salir del menú del árbol AVL");
                                break;
                            default:
                                System.out.println("Esta opción no está disponible. Intente con uno que sí sea válido");
                                break;
                        }
                    } while (opcion2 != 5);
                    break;
                case 2:
                    System.out.println("Usted eligió Heap");
                    do {
                        System.out.println("MENÚ DE USUARIO DE HEAP");
                        System.out.println("¿Que acción quiere realizar? (Ingrese el número que se especifica)\n"
                                + "1.- Agregar clave\n2.- Eliminar raíz\n3.- Mostrar árbol\n4.- Salir");
                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                NodoEnteros padre;
                                int HI;
                                System.out.println("Usted eligió agregar clave en el Heap");
                                System.out.println("Ingrese la clave");
                                dato = sc.nextInt();
                                if (heap.root == null) {
                                    NodoEnteros a = new NodoEnteros(dato, 0);
                                    heap.add(null, a, hijo);
                                    hijo++;
                                } else {
                                    padre = heap.buscarNodoPadre(dato, hijo);
                                    NodoEnteros b = new NodoEnteros(dato, hijo);
                                    heap.add(padre, b, hijo);
                                    hijo++;
                                }
                                System.out.println("Listo. Se ingresó la clave al heap");
                                break;
                            case 2:
                                System.out.println("Usted eligió eliminar la raíz en el Heap");
                                if (heap.root != null) {
                                    System.out.println("La raíz (" + heap.root.valor + ")será eliminada.");
                                    System.out.println("Se eliminó la raíz (" + heap.root.valor + ")");
                                    heap.eliminarRaiz();
                                    hijo--;
                                } else {
                                    System.out.println("No hay una raíz para eliminar. Ingrese uno");
                                }
                                break;
                            case 3:
                                System.out.println("Usted eligió imprimir el Heap");
                                if (heap.root != null) {
                                    System.out.println("Mostrando heap en BFS...");
                                    heap.breadthFrist();
                                } else {
                                    System.out.println("No hay nodos en el heap. Ingrese una clave para poder imprimir el heap.");
                                }
                                break;
                            case 4:
                                System.out.println("Ok, se procede a salir del menú del Heap");
                                break;
                            default:
                                System.out.println("Esta opción no está disponible. Intente con uno que sí sea válido");
                                break;
                        }
                    } while (opcion2 != 4);
                    break;
                case 3:
                    System.out.println("Usted eligió Árbol de expresión aritmética");
                    do {
                        System.out.println("MENÚ DE USUARIO DE ÁRBOL DE EXPRESIÓN ARITMÉTICA");
                        System.out.println("¿Que acción quiere realizar? (Ingrese el número que se especifica)\n"
                                + "1.- Ingresar expresión\n2.- Mostrar árbol\n3.- Resolver\n4.- Salir");
                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                System.out.println("Usted eligió ingresar la expresión");
                                if (AEA) {
                                    System.out.println("Ya hay una expresión guardada en el programa");
                                    do {
                                        System.out.println("¿Desea eliminar la expresión y agregar otra?\n"
                                                + " 1) Sí     2) No    (Ingrese el número)");
                                        opcionAEA = sc.nextInt();
                                        switch (opcionAEA) {
                                            case 1:
                                                System.out.println("Ok. Se ingresará una nueva expresion");
                                                AEA = false;
                                                break;
                                            case 2:
                                                System.out.println("Ok. Se regresará al menú principal");
                                                AEA = true;
                                                break;
                                            default:
                                                System.out.println("Opción no válida. Ingrese una correcta");
                                                break;
                                        }
                                    } while (opcionAEA != 1 && opcionAEA != 2);
                                }
                                if (!AEA) {
                                    expresionlista.clear();
                                    unaVez = false;
                                    arbolEx.root = null;
                                    String letra;
                                    System.out.println("Ingrese la expresion");
                                    System.out.println("IMPORTANTE: Ponga un parentesis izquierdo obligatorio al inicio "
                                            + "y un parentesis derecho obligatorio al final de toda la expresion");
                                    expresion = sc.next();
                                    i = 0;
                                    j = 0;
                                    while (i < expresion.length()) {
                                        letra = String.valueOf(expresion.charAt(i));
                                        esDigito = arbolEx.EsNumero(letra);
                                        if (esDigito) {
                                            do {
                                                j = i + 1;
                                                digito = String.valueOf(expresion.charAt(j));
                                                esDigito = arbolEx.EsNumero(digito);
                                                if (digito.equals(".")) {
                                                    letra += digito;
                                                    i = j;
                                                    j++;
                                                    if (j < expresion.length()) {
                                                        digito = String.valueOf(expresion.charAt(j));
                                                    }
                                                    esDigito = arbolEx.EsNumero(digito);
                                                }
                                                if (esDigito) {
                                                    do {
                                                        letra += digito;
                                                        i = j;
                                                        j++;
                                                        if (j < expresion.length()) {
                                                            digito = String.valueOf(expresion.charAt(j));
                                                        }
                                                        esDigito = arbolEx.EsNumero(digito);
                                                    } while (esDigito && j != expresion.length());
                                                }
                                            } while (esDigito||digito.equals(".") && j != expresion.length());
                                        }
                                        expresionlista.add(letra);
                                        i++;
                                    }
                                    boolean parentesis = arbolEx.Parentesis(expresionlista);
                                    if (!parentesis) {
                                        System.out.println("Los parentesis no fueron colocados correctamente");
                                        break;
                                    }
                                    expPO = arbolEx.CrearArbolParte1(expresionlista);
                                    //System.out.println(expPO);
                                    for (i = 0; i < expPO.size(); i++) {
                                        expresionpostlista.add(expPO.elementAt(i));
                                    }
                                    arbolEx.root = arbolEx.CrearArbolParte2(expresionpostlista, arbolEx);
                                    //System.out.println("PostOrden");
                                    arbolEx.postOrden(arbolEx.root);
                                    AEA = true;
                                    System.out.println("Listo. Se creó el árbol para la expresión aritmética");
                                }
                                break;
                            case 2:
                                System.out.println("Usted eligió imprimir el árbol de expresión aritmética guardado");
                                if (AEA) {
                                    System.out.println("Mostrando el árbol de expresión aritmética en BFS...");
                                    arbolEx.breadthFirst();
                                } else {
                                    System.out.println("No ha ingresado la expresión aritmética. Ingresela para ver su árbol"
                                            + " de expresión aritmética");
                                }
                                break;
                            case 3:
                                System.out.println("Usted eligió resolver la expresión aritmética guardada");
                                if (AEA) {
                                    resultadofinal = arbolEx.notacionPolacaInversa();
                                    if (!unaVez) {
                                        resultado = resultadofinal;
                                    }
                                    unaVez = true;
                                    System.out.println("RESULTADO DE LA EXPRESIÓN ARITMÉTICA: " + resultado);
                                } else {
                                    System.out.println("No ha ingresado la expresión aritmética. Ingresela para resolver la"
                                            + " expresión aritmética");
                                }
                                break;
                            case 4:
                                System.out.println("Ok, se procede a salir del menú del árbol de expresión aritmética");
                                break;
                            default:
                                System.out.println("Esta opción no está disponible. Intente con uno que sí sea válido");
                                break;
                        }
                    } while (opcion2 != 4);
                    break;
                case 4:
                    System.out.println("Gracias por usar el programa");
                    break;
                default:
                    System.out.println("Esta opción no está disponible. Intente con uno que sí sea válido");
                    break;
            }
        } while (opcion1 != 4);
    }
}
