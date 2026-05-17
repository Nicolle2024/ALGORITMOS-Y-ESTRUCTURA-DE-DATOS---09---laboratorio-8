package avltree;

import exceptions.ItemDuplicated;

public class BSTree<E extends Comparable<E>> {
    protected Node<E> root;

    public BSTree() {
        this.root = null;
    }

    // ---------- INSERTAR ----------

    public void insert(E x) throws ItemDuplicated {
        root = insert(x, root);
    }

    protected Node<E> insert(E x, Node<E> node) throws ItemDuplicated {
        if (node == null) return new Node<>(x);
        int cmp = x.compareTo(node.data);
        if (cmp == 0) throw new ItemDuplicated(x + " ya existe.");
        if (cmp < 0) node.left  = insert(x, node.left);
        else         node.right = insert(x, node.right);

        return node;
    }

    // ---------- BUSCAR ----------

    public boolean search(E x) {
        return search(x, root);
    }

    private boolean search(E x, Node<E> node) {
        if (node == null) return false;
        int cmp = x.compareTo(node.data);
        if (cmp == 0) return true;
        if (cmp < 0)  return search(x, node.left);
        return search(x, node.right);
    }

    // ---------- RECORRIDOS ----------

    public void inOrder() {
        inOrder(root);   
        System.out.println();
    }
    
    public void preOrder() {
        preOrder(root);  
        System.out.println();
    }
    
    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void inOrder(Node<E> n) {
        if (n != null) {
            inOrder(n.left);
            System.out.print(n.data + " ");
            inOrder(n.right);
        }
    }
    
    private void preOrder(Node<E> n) {
        if (n != null) {
            System.out.print(n.data + " ");
            preOrder(n.left);
            preOrder(n.right);
        }
    }
    
    private void postOrder(Node<E> n) {
        if (n != null) {
            postOrder(n.left);
            postOrder(n.right);
            System.out.print(n.data + " ");
        }
    }

    // ---------- ALTURA ----------

    public int height() {
        return height(root);
    }
    
    protected int height(Node<E> n) {
        if (n == null) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    // ---------- IMPRIMIR ÁRBOL ----------

    public void printTree() {
        if (root == null) {
            System.out.println("[Árbol vacío]");
            return;
        }
        printTree(root, "", "");
    }

    private void printTree(Node<E> node, String prefTop, String prefBot) {
        if (node == null) return;

        // 1. Subárbol derecho (se dibuja arriba)
        printTree(node.right, prefTop + "    ", prefTop + " |  ");

        // 2. Nodo actual con formato estético
        System.out.print(prefTop + " +-- [" + node.data + "]\n");

        // 3. Subárbol izquierdo (se dibuja abajo)
        printTree(node.left, prefBot + " |  ", prefBot + "    ");
    }

    // ---------- ELIMINAR ----------

    public void delete(E x) {
        root = delete(x, root);
    }

    protected Node<E> delete(E x, Node<E> node) {
        if (node == null) {
            System.out.println(x + " no encontrado.");
            return null;
        }
        int cmp = x.compareTo(node.data);
        if      (cmp < 0) node.left  = delete(x, node.left);
        else if (cmp > 0) node.right = delete(x, node.right);
        else {
            if (node.left == null && node.right == null) return null;
            if (node.left  == null) return node.right;
            if (node.right == null) return node.left;
            
            Node<E> succ = minNode(node.right);
            node.data  = succ.data;
            node.right = delete(succ.data, node.right);
        }
        return node;
    }

    protected Node<E> minNode(Node<E> n) {
        while (n.left != null) n = n.left;
        return n;
    }

    // ---------- BFS RECURSIVO ----------

    public void levelOrder() {
        int h = height();
        for (int i = 0; i <= h; i++) {
            printLevel(root, i);
        }
        System.out.println();
    }
    
    private void printLevel(Node<E> n, int level) {
        if (n == null) return;
        if (level == 0) {
            System.out.print(n.data + " ");
            return;
        }
        printLevel(n.left,  level - 1);
        printLevel(n.right, level - 1);
    }
}