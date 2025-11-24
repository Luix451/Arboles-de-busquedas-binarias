
package org.knowm.xchart.arbola;

public class ArbolA {

    // ============================
    //   CLASE NODO DEL BST
    // ============================
    class Nodo {
        int clave;
        Nodo izquierda, derecha;

        Nodo(int clave) {
            this.clave = clave;
        }
    }

    // ============================
    //   ÁRBOL BINARIO DE BÚSQUEDA
    // ============================
    private Nodo raiz;

    // -------- INSERTAR --------
    public void insertar(int clave) {
        raiz = insertarRec(raiz, clave);
    }

    private Nodo insertarRec(Nodo nodo, int clave) {
        if (nodo == null) return new Nodo(clave);

        if (clave < nodo.clave)
            nodo.izquierda = insertarRec(nodo.izquierda, clave);
        else if (clave > nodo.clave)
            nodo.derecha = insertarRec(nodo.derecha, clave);

        return nodo;
    }

    // -------- BUSCAR CON RECORRIDO --------
    public boolean buscar(int clave) {
        System.out.print("Buscando " + clave + " | Recorrido: ");
        return buscarRec(raiz, clave);
    }

    private boolean buscarRec(Nodo nodo, int clave) {
        if (nodo == null) {
            System.out.println("null → NO ENCONTRADO");
            return false;
        }

        System.out.print(nodo.clave + " → ");

        if (clave == nodo.clave) {
            System.out.println("ENCONTRADO");
            return true;
        }

        if (clave < nodo.clave)
            return buscarRec(nodo.izquierda, clave);
        else
            return buscarRec(nodo.derecha, clave);
    }

    // -------- ELIMINAR --------
    public void eliminar(int clave) {
        raiz = eliminarRec(raiz, clave);
    }

    private Nodo eliminarRec(Nodo nodo, int clave) {
        if (nodo == null) return null;

        if (clave < nodo.clave) {
            nodo.izquierda = eliminarRec(nodo.izquierda, clave);
        } else if (clave > nodo.clave) {
            nodo.derecha = eliminarRec(nodo.derecha, clave);
        } else {

            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha == null) return nodo.izquierda;

            Nodo sucesor = minimo(nodo.derecha);
            nodo.clave = sucesor.clave;
            nodo.derecha = eliminarRec(nodo.derecha, sucesor.clave);
        }

        return nodo;
    }

    private Nodo minimo(Nodo nodo) {
        while (nodo.izquierda != null)
            nodo = nodo.izquierda;
        return nodo;
    }

    // -------- INORDER --------
    public void inorder() {
        inorderRec(raiz);
        System.out.println();
    }

    private void inorderRec(Nodo nodo) {
        if (nodo != null) {
            inorderRec(nodo.izquierda);
            System.out.print(nodo.clave + " ");
            inorderRec(nodo.derecha);
        }
    }

    // ============================
    //   MÉTODO MAIN
    // ============================
    public static void main(String[] args) {

        ArbolA arbol = new ArbolA();

        int[] A = {10, 43, 24, -10, 54, 0, 23, 82, 43};

        // Crear árbol inicial
        for (int x : A) arbol.insertar(x);

        System.out.println("Árbol inicial (Inorder):");
        arbol.inorder();

        // --- BUSCAR CLAVES ---
        int[] buscar = {22, 0, 24, 23};

        System.out.println("\nBÚSQUEDAS:");
        for (int x : buscar) {
            arbol.buscar(x);
        }

        // --- INSERTAR NUEVAS CLAVES ---
        int[] nuevas = {-5, -3, 22, 44};
        for (int x : nuevas) arbol.insertar(x);

        System.out.println("\nÁrbol después de insertar {-5, -3, 22, 44}:");
        arbol.inorder();

        // --- ELIMINAR CLAVES ---
        int[] eliminar = {10, 54, 82};
        for (int x : eliminar) arbol.eliminar(x);

        System.out.println("\nÁrbol después de eliminar {10, 54, 82}:");
        arbol.inorder();
    }
}
