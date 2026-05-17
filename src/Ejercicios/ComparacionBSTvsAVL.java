package Ejercicios;

import avltree.BSTree; 
import avltree.AVLTree; 
import exceptions.ItemDuplicated; 
import java.util.Arrays; 

public class ComparacionBSTvsAVL { 

    static void poblar(BSTree<Integer> t, int[] datos) { 
        for (int d : datos) { 
            try { 
                t.insert(d); 
            } catch (ItemDuplicated e) { 
                System.out.println("Dato repetido: " + e.getMessage()); 
            } 
        } 
    } 

  
    static void comparar(String titulo, int[] seq) { 
        System.out.println(titulo); 
        System.out.println("Secuencia utilizada: " + Arrays.toString(seq)); 
        System.out.println("......................."); 

        BSTree<Integer> bst = new BSTree<>(); 
        AVLTree<Integer> avl = new AVLTree<>(); 

        poblar(bst, seq); 
        poblar(avl, seq); 
  
        System.out.println("\n- Árbol BST -"); 
        System.out.println("Altura del árbol: " + bst.height()); 
        System.out.println("\nEstructura del árbol:"); 
        bst.printTree(); 
        System.out.println("\nRecorrido InOrden:"); 
        bst.inOrder(); 

        // AVL 

        System.out.println("\n- Árbol AVL -"); 
        System.out.println("Altura del árbol: " + avl.height()); 
        System.out.println("\nEstructura del árbol:"); 
        avl.printTree(); 
        System.out.println("\nRecorrido InOrden:"); 
        avl.inOrder(); 

        // Comparación 

        int diff = bst.height() - avl.height(); 

        System.out.println("\n- Comparación -"); 

        System.out.println( 

                "Diferencia de altura: " + diff + 

                (diff > 0 

                        ? "\nEl BST es más alto y menos eficiente" 

                        : "\nAmbos árboles tienen la misma altura") 

        ); 

  

        int buscar = 37; 

        System.out.println("\n- Búsqueda -"); 
        System.out.println("Valor buscado: " + buscar); 
        System.out.println("Resultado en BST: " + bst.search(buscar)); 
        System.out.println("Resultado en AVL: " + avl.search(buscar)); 
        System.out.println("\n.............\n"); 

    } 

    public static void main(String[] args) { 

        comparar("CASO 1 – Datos ordenados", new int[]{12, 24, 36, 48, 57, 69, 81} 

        ); 
        comparar("CASO 2 – Datos desordenados", new int[]{44, 18, 73, 9, 37, 62, 85, 14, 29, 53, 91} 

        ); 

    } 

} 