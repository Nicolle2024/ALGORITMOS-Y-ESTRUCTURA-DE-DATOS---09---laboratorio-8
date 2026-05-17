package Ejercicios;

import avltree.AVLTree; 

import exceptions.ItemDuplicated; 

  

public class TestPreorden { 

  

    static AVLTree<Integer> crear(int... vals) { 

        AVLTree<Integer> avl = new AVLTree<>(); 

        for (int v : vals) { 

            try { avl.insert(v); } 

            catch (ItemDuplicated e) { System.out.println("Dato repetido: " + e.getMessage()); } 

        } 

        return avl; 

    } 

  

    public static void main(String[] args) { 

        System.out.println("Recorrido en preorden en un árbol AVL \n"); 

        AVLTree<Integer> t1 = crear(33, 12, 58, 7, 25, 46, 69); 

        System.out.println("Primer árbol AVL:"); 

        t1.printTree(); 

        System.out.println("Recorrido PreOrden:"); 

        t1.preOrder(); 

        System.out.println("Recorrido InOrden:"); 

        t1.inOrder(); 

        AVLTree<Integer> t2 = crear(14, 27, 35, 48, 53, 66, 79); 

        System.out.println("\nSegundo árbol AVL:"); 

        t2.printTree(); 

        System.out.println("Recorrido PreOrden:"); 

        t2.preOrder(); 

        System.out.println("Recorrido InOrden:"); 

        t2.inOrder(); 

        AVLTree<Integer> t3 = crear(9, 4, 17, 2, 6, 13, 21, 5); 

        System.out.println("\nTercer árbol AVL:"); 

        t3.printTree(); 

        System.out.println("Recorrido PreOrden:"); 

        t3.preOrder(); 

        System.out.println("Recorrido InOrden:"); 

        t3.inOrder(); 

    } 

} 