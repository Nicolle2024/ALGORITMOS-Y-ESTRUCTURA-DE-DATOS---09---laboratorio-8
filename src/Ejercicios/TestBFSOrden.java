package Ejercicios;
 
import avltree.AVLTree;
import exceptions.ItemDuplicated;
 
public class TestBFSOrden {
 
    public static void main(String[] args) {
 
        AVLTree<Integer> avl = new AVLTree<>();
        int[] datos = {50, 30, 70, 20, 40, 60, 80, 10, 25, 65};
 
        for (int d : datos) {
            try {
                avl.insert(d);
            } catch (ItemDuplicated e) {
                System.out.println("Duplicado: " + e.getMessage());
            }
        }
 
        System.out.println("Estructura del árbol:");
        avl.printTree();
 
        System.out.println("\nRecorrido por niveles esperado:");
        System.out.println("50, 30, 70, 20, 40, 60, 80, 10, 25, 65");
 
        System.out.println("\nRecorrido por niveles obtenido:");
        avl.levelOrder();
 
        System.out.println("\nAltura del árbol: " + avl.height());
 
        System.out.println("\nComparación con otros recorridos:");
        System.out.println("Inorden  :"); avl.inOrder();
        System.out.println("Preorden :"); avl.preOrder();
        System.out.println("Postorden:"); avl.postOrder();
    }
}
