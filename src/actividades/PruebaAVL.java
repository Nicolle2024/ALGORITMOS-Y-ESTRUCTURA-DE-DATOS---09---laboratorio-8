package actividades;
 
import avltree.AVLTree;
import exceptions.ItemDuplicated;
 
public class PruebaAVL {
 
    static void sep(String titulo) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(50));
    }
 
    static void ins(AVLTree<Integer> avl, int val) {
        try {
            avl.insert(val);
            System.out.println("  Se insertó: " + val);
        } catch (ItemDuplicated e) {
            System.out.println("  Dato duplicado: " + e.getMessage());
        }
    }
 
    public static void main(String[] args) {
 
        // PRUEBA 1: Sin rotación
        sep("PRUEBA 1 – Sin rotación");
        AVLTree<Integer> t1 = new AVLTree<>();
        ins(t1, 50); ins(t1, 30); ins(t1, 70);
        System.out.println("Árbol:");
        t1.printTree();
        System.out.println("Inorden:");
        t1.inOrder();
 
        // PRUEBA 2: RSR — Izquierda-Izquierda
        sep("PRUEBA 2 – Rotación simple derecha (Izquierda-Izquierda)");
        AVLTree<Integer> t2 = new AVLTree<>();
        ins(t2, 30); ins(t2, 20); ins(t2, 10);
        System.out.println("Árbol:");
        t2.printTree();
        t2.inOrder();
 
        // PRUEBA 3: RSL — Derecha-Derecha
        sep("PRUEBA 3 – Rotación simple izquierda (Derecha-Derecha)");
        AVLTree<Integer> t3 = new AVLTree<>();
        ins(t3, 10); ins(t3, 20); ins(t3, 30);
        System.out.println("Árbol:");
        t3.printTree();
        t3.inOrder();
 
        // PRUEBA 4: RDR — Izquierda-Derecha
        sep("PRUEBA 4 – Rotación doble derecha (Izquierda-Derecha)");
        AVLTree<Integer> t4 = new AVLTree<>();
        ins(t4, 30); ins(t4, 10); ins(t4, 20);
        System.out.println("Árbol:");
        t4.printTree();
        t4.inOrder();
 
        // PRUEBA 5: RDL — Derecha-Izquierda
        sep("PRUEBA 5 – Rotación doble izquierda (Derecha-Izquierda)");
        AVLTree<Integer> t5 = new AVLTree<>();
        ins(t5, 10); ins(t5, 30); ins(t5, 20);
        System.out.println("Árbol:");
        t5.printTree();
        t5.inOrder();
 
        // PRUEBA 6: Eliminar hoja
        sep("PRUEBA 6 – Eliminación de nodo hoja");
        AVLTree<Integer> t6 = new AVLTree<>();
        ins(t6, 50); ins(t6, 30); ins(t6, 70);
        System.out.println("Antes:");
        t6.printTree();
        t6.delete(30);
        System.out.println("Después de eliminar 30:");
        t6.printTree();
 
        // PRUEBA 7: Eliminar nodo con un hijo
        sep("PRUEBA 7 – Eliminación de nodo con un hijo");
        AVLTree<Integer> t7 = new AVLTree<>();
        ins(t7, 50); ins(t7, 30); ins(t7, 70); ins(t7, 20);
        System.out.println("Antes:");
        t7.printTree();
        t7.delete(30);
        System.out.println("Después:");
        t7.printTree();
 
        // PRUEBA 8: Dos hijos
        sep("PRUEBA 8 – Eliminación de nodo con dos hijos");
        AVLTree<Integer> t8 = new AVLTree<>();
        ins(t8, 50); ins(t8, 30); ins(t8, 70);
        ins(t8, 20); ins(t8, 40); ins(t8, 60); ins(t8, 80);
        System.out.println("Antes:");
        t8.printTree();
        t8.delete(50);
        System.out.println("Después de eliminar 50:");
        t8.printTree();
 
        // PRUEBA 9: Eliminación con rotación
        sep("PRUEBA 9 – Eliminación con posible rotación");
        AVLTree<Integer> t9 = new AVLTree<>();
        ins(t9, 40); ins(t9, 20); ins(t9, 75);
        ins(t9, 10); ins(t9, 30); ins(t9, 50); ins(t9, 80);
        System.out.println("Antes:");
        t9.printTree();
        t9.delete(10);
        System.out.println("Después:");
        t9.printTree();
 
        // PRUEBA 10: Caso completo
        sep("PRUEBA 10 – Secuencia completa con rotaciones");
        AVLTree<Integer> t10 = new AVLTree<>();
        for (int v : new int[]{40, 30, 20, 60, 50, 70, 10, 25, 35, 65}) ins(t10, v);
 
        System.out.println("Árbol final:");
        t10.printTree();
 
        System.out.println("Inorden:");
        t10.inOrder();
 
        System.out.println("Preorden:");
        t10.preOrder();
 
        System.out.println("Por niveles:");
        t10.levelOrder();
 
        System.out.println("Altura del árbol: " + t10.height());
    }
}
