package actividades; 

import avltree.AVLTree; 
import exceptions.ItemDuplicated; 

public class PruebaActividad1 { 

    public static void main(String[] args) { 

  

        AVLTree<Integer> avl = new AVLTree<>(); 

        int[] claves = {30, 15, 20, 50, 40, 60, 70, 10, 25, 45, 55, 65, 75}; 

  

        System.out.println(" ACTIVIDAD 1 \n"); 
        System.out.println("Voy a insertar estos valores en el árbol:"); 
        System.out.println("30, 15, 20, 50, 40, 60, 70, 10, 25, 45, 55, 65, 75\n"); 

        for (int k : claves) { 

            try { 
                System.out.println("Insertando: " + k); 
                avl.insert(k); 
  
                System.out.println("Así va quedando el árbol:"); 
                avl.printTree(); 

                System.out.println("Recorrido InOrden:"); 
                avl.inOrder(); 

                System.out.println("La altura del árbol es: " + avl.height()); 

            } catch (ItemDuplicated e) { 

                System.out.println("Ese valor ya existe en el árbol, no se puede insertar."); 

                System.out.println("Mensaje del error: " + e.getMessage()); 

            } 

        } 

  

        System.out.println(" ÁRBOL AVL FINAL "); 
        avl.printTree(); 

        System.out.println("Altura final del árbol: " + avl.height()); 

    } 

} 