package org.knowm.xchart.arbolc;

import java.util.ArrayList;
import java.util.List;

public class ArbolC {

    // ------------------ Nodo ------------------
    static class Node {
        String key;
        Node left, right;

        public Node(String key) {
            this.key = key;
        }
    }

    // ------------------ Árbol BST ------------------
    static class BinarySearchTree {
        Node root;

        public void insert(String key) {
            root = insertRec(root, key);
        }

        private Node insertRec(Node root, String key) {
            if (root == null) return new Node(key);

            if (key.compareTo(root.key) < 0)
                root.left = insertRec(root.left, key);
            else if (key.compareTo(root.key) > 0)
                root.right = insertRec(root.right, key);

            return root;
        }

        // ---- Búsqueda con recorrido ----
        public boolean searchWithPath(String key, List<String> path) {
            Node current = root;

            while (current != null) {
                path.add(current.key);

                if (key.equals(current.key))
                    return true;

                if (key.compareTo(current.key) < 0)
                    current = current.left;
                else
                    current = current.right;
            }

            return false;
        }

        // ---- Recorrido inorder (para mostrar el árbol) ----
        public void inorder() {
            inorderRec(root);
            System.out.println();
        }

        private void inorderRec(Node n) {
            if (n != null) {
                inorderRec(n.left);
                System.out.print(n.key + " ");
                inorderRec(n.right);
            }
        }
    }

    // ------------------ MAIN ------------------
    public static void main(String[] args) {

        
        String[] claves = {"A","Y","E","F","G","X","W","U","Z","R","B"};

        BinarySearchTree bst = new BinarySearchTree();

        for (String c : claves) {
            bst.insert(c);
        }

        System.out.println("\nÁrbol C (inorder, ordenado):");
        bst.inorder();

        // ----- Búsquedas -----
        String[] buscar = {"U", "V", "W"};

        System.out.println("\n--- BÚSQUEDAS ---");

        for (String key : buscar) {
            List<String> path = new ArrayList<>();

            boolean found = bst.searchWithPath(key, path);

            System.out.println("\nBuscar clave: " + key);
            System.out.println("Recorrido: " + path);

            if (found)
                System.out.println("Resultado:  La clave SÍ está en el árbol.");
            else
                System.out.println("Resultado:  La clave NO está en el árbol.");
        }
    }
}
