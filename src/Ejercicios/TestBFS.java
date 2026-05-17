package Ejercicios;
 
import avltree.AVLTree;
import exceptions.ItemDuplicated;
 
public class TestBFS {
 
    static void ins(AVLTree<Integer> avl, int val) {
        try {
            avl.insert(val);
        } catch (ItemDuplicated e) {
            System.out.println("Duplicado: " + e.getMessage());
        }
    }
 
    public static void main(String[] args) {
 
        System.out.println("  ÁRBOL 1");
        System.out.println("..............");
 
        AVLTree<Integer> avl1 = new AVLTree<>();
        for (int v : new int[]{55, 33, 77, 22, 44, 66, 88, 11, 27, 63})
            ins(avl1, v);
 
        System.out.println("Estructura del árbol:");
        avl1.printTree();
        System.out.println("\nRecorrido por niveles (BFS recursivo):");
        avl1.levelOrder();
 
        System.out.println("\nRecorrido inorden:");
        avl1.inOrder();
        System.out.println("\nRecorrido preorden:");
        avl1.preOrder();
        System.out.println("\nAltura: " + avl1.height());
 
        System.out.println("  ÁRBOL 2");
        System.out.println("..............");
 
        AVLTree<Integer> avl2 = new AVLTree<>();
        for (int v : new int[]{15, 25, 35, 45, 55, 65, 75})
            ins(avl2, v);
 
        System.out.println("Estructura del árbol:");
        avl2.printTree();
        System.out.println("\nRecorrido por niveles (BFS recursivo):");
        avl2.levelOrder();
        System.out.println("\nRecorrido inorden:");
        avl2.inOrder();
        System.out.println("\nRecorrido preorden:");
        avl2.preOrder();
        System.out.println("\nAltura: " + avl2.height());
    }
}
