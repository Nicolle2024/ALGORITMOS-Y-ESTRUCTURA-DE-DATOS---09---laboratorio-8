package Ejercicios;


import avltree.AVLTree; 

import exceptions.ItemDuplicated; 

  

public class TestEliminacionAVL { 

  

    public static void main(String[] args) { 

  

        AVLTree<Integer> avl = new AVLTree<>(); 

  

        int[] datos = {42, 17, 68, 9, 26, 57, 81, 13, 34, 49, 63, 72, 88, 95}; 

  

        System.out.println("Eliminación en un árbol AVL.\n"); 

        for (int d : datos) { 

            try { 

                avl.insert(d); 

            } catch (ItemDuplicated e) { 

                System.out.println("Dato repetido: " + e.getMessage()); 

            } 

        } 

  

        System.out.println("Estado inicial del árbol:"); 

        avl.printTree(); 

        System.out.println("\nRecorrido InOrden:"); 

        avl.inOrder(); 

        System.out.println("\nAltura actual del árbol: " + avl.height()); 

  

        int[] eliminar = {13, 26, 42, 68, 17, 57}; 

  

        for (int k : eliminar) { 

            System.out.println("..............."); 

            System.out.println("Eliminando el valor: " + k); 

            System.out.println("..............."); 

            avl.delete(k); 

            System.out.println("\nEstado actual del árbol:"); 

            avl.printTree(); 

            System.out.println("\nRecorrido InOrden:"); 

            avl.inOrder(); 

            System.out.println("\nNueva altura del árbol: " + avl.height()); 

        } 

  

        System.out.println("\n Árbol después de las eliminaciones "); 

        avl.printTree(); 

    } 

} 