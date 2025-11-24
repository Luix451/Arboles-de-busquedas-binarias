
package org.knowm.xchart.arbol_b;

import java.util.*;

class Nodo {
    int clave;
    Nodo izq, der;

    public Nodo(int clave) {
        this.clave = clave;
        izq = der = null;
    }
}

class ArbolBST {
    Nodo raiz;

    public void insertar(int clave) {
        raiz = insertarRec(raiz, clave);
    }

    private Nodo insertarRec(Nodo nodo, int clave) {
        if (nodo == null) return new Nodo(clave);
        if (clave < nodo.clave) nodo.izq = insertarRec(nodo.izq, clave);
        else nodo.der = insertarRec(nodo.der, clave);
        return nodo;
    }

    public boolean buscar(int clave) {
        System.out.print("Buscar " + clave + ": recorrido -> ");
        return buscarRec(raiz, clave);
    }

    private boolean buscarRec(Nodo nodo, int clave) {
        if (nodo == null) {
            System.out.println("null (no encontrado)");
            return false;
        }

        System.out.print(nodo.clave + " ");

        if (clave == nodo.clave) {
            System.out.println("(encontrado)");
            return true;
        }

        if (clave < nodo.clave) return buscarRec(nodo.izq, clave);
        else return buscarRec(nodo.der, clave);
    }

    // === MÉTODO PARA IMPRIMIR EL ÁRBOL ===
    public void imprimirArbol() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        imprimirArbolRec(raiz, 0);
    }

    private void imprimirArbolRec(Nodo nodo, int nivel) {
        if (nodo == null) return;

        imprimirArbolRec(nodo.der, nivel + 1);

        System.out.println("   ".repeat(nivel) + nodo.clave);

        imprimirArbolRec(nodo.izq, nivel + 1);
    }
}

public class Arbol_B {

    public static void main(String[] args) {

        int[] clavesIniciales = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};

        ArbolBST arbol = new ArbolBST();

        for (int c : clavesIniciales) arbol.insertar(c);

        // Búsquedas
        System.out.println("\n=== Búsquedas ===");
        arbol.buscar(23);
        arbol.buscar(24);
        arbol.buscar(25);

        // Insertar nuevas claves
        System.out.println("\n=== Insertando {24, 26, 27} ===");
        arbol.insertar(24);
        arbol.insertar(26);
        arbol.insertar(27);

        // Mostrar el árbol final
        System.out.println("\n=== Árbol final ===");
        arbol.imprimirArbol();
    }
}
