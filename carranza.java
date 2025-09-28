// datos lineales y no lineales en Java
import java.util.*;

public class carranza {
    public static void main(String[] args) {
        
        // ---------------- LINEALES ----------------
        System.out.println("=== Estructuras de Datos Lineales ===");
        
        // Array (arreglo)
        int[] arreglo = {1, 2, 3, 4, 5};
        System.out.println("Array: " + Arrays.toString(arreglo));
        
        // Lista (ArrayList)
        List<String> lista = new ArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("C");
        System.out.println("ArrayList: " + lista);
        
        // Cola (Queue)
        Queue<String> cola = new LinkedList<>();
        cola.add("Primero");
        cola.add("Segundo");
        cola.add("Tercero");
        System.out.println("Queue: " + cola);
        
        // Pila (Stack)
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Stack: " + pila);
        
        
        // ---------------- NO LINEALES ----------------
        System.out.println("\n=== Estructuras de Datos No Lineales ===");
        
        // Conjunto (Set - no lineal en organización)
        Set<String> conjunto = new HashSet<>();
        conjunto.add("Rojo");
        conjunto.add("Verde");
        conjunto.add("Azul");
        System.out.println("HashSet: " + conjunto);
        
        // Mapa (Map - pares clave-valor)
        Map<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Uno");
        mapa.put(2, "Dos");
        mapa.put(3, "Tres");
        System.out.println("HashMap: " + mapa);
        
        // Árbol Binario (ejemplo simple)
        Nodo raiz = new Nodo(50);
        raiz.izq = new Nodo(30);
        raiz.der = new Nodo(70);
        raiz.izq.izq = new Nodo(20);
        raiz.izq.der = new Nodo(40);
        raiz.der.izq = new Nodo(60);
        raiz.der.der = new Nodo(80);
        
        System.out.print("Árbol Binario (inorden): ");
        inOrden(raiz);
    }
    
    // Clase para Árbol Binario
    static class Nodo {
        int valor;
        Nodo izq, der;
        Nodo(int val) { valor = val; }
    }
    
    // Recorrido inorden
    static void inOrden(Nodo nodo) {
        if (nodo != null) {
            inOrden(nodo.izq);
            System.out.print(nodo.valor + " ");
            inOrden(nodo.der);
        }
    }
}
