package Ejercicios;

import avltree.AVLTree; 

import exceptions.ItemDuplicated; 

  

public class TestInsercionEliminacion { 

    public static void main(String[] args) { 

        AVLTree avl = new AVLTree(); 

  

        System.out.println("=== Inserción y eliminación en un árbol AVL ===\n"); 

  

        int[] insertar = {42, 18, 67, 11, 29, 53, 74, 7, 24, 38, 46, 59, 71, 83, 3}; 

        System.out.println(" Agregando valores "); 

        for (int k : insertar) { 

            try { 

                avl.insert(k); 

                System.out.println("Valor agregado " + k + "  | Altura actual: " + avl.height()); 

            } catch (ItemDuplicated e) { 

                System.out.println("Dato repetido: " + e.getMessage()); 

            } 

        } 

  

        System.out.println("\n como quedo el arbol después de las inserciones:"); 

        avl.printTree(); 

        System.out.println("Recorrido InOrden:"); 

        avl.inOrder(); 

        int[] eliminar = {3, 11, 42, 67, 18}; 

        System.out.println("\n Eliminando valores "); 

  

        for (int k : eliminar) { 

            System.out.println("Eliminando el valor " + k + "..."); 

            avl.delete(k); 

            avl.printTree(); 

            System.out.println("Recorrido InOrden:"); 

            avl.inOrder(); 

            System.out.println("Altura actual: " + avl.height() + "\n"); 

        } 

  

        System.out.println("Estado final del árbol:"); 

        avl.printTree(); 

    } 

} 