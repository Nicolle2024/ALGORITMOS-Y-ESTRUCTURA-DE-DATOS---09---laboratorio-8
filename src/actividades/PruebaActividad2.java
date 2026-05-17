package actividades; 

import avltree.AVLTree; 

import exceptions.ItemDuplicated; 

  

public class PruebaActividad2 { 
	
    static AVLTree<Integer> avl = new AVLTree<>(); 

    static void buildTree() { 

        int[] datos = {33, 20, 45, 12, 26, 41, 56, 6, 15, 24, 35, 44, 48, 59, 17, 38, 46, 53, 65, 50}; 

        for (int d : datos) { 
            try { 
                avl.insert(d); 

            } catch (ItemDuplicated e) { 

                System.out.println("Elemento repetido: " + e.getMessage()); 

            } 

        } 

    } 

  

    public static void main(String[] args) { 

        buildTree(); 

        System.out.println(" Eliminación de nodos en el árbol AVL \n"); 

        System.out.println("Este es el árbol al inicio:"); 

        avl.printTree(); 

        System.out.println("Recorrido InOrden:"); 

        avl.inOrder(); 

        System.out.println(); 

        int[] eliminar = {12, 33, 46, 59, 45, 56}; 

  

        for (int k : eliminar) { 

            System.out.println(" Voy a eliminar el valor: " + k ); 

            avl.delete(k); 

            System.out.println("Así queda el árbol:"); 

            avl.printTree(); 

            System.out.println("Recorrido InOrden:"); 

            avl.inOrder(); 

            System.out.println("La altura actual del árbol es: " + avl.height()); 

            System.out.println(); 

        } 

  

        System.out.println("Final"); 

  

        avl.printTree(); 

    } 

} 