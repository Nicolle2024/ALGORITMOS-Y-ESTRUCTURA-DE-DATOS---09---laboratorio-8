package Ejercicios; 

import avltree.AVLTree; 
import exceptions.ItemDuplicated; 

public class GestorTicketsAVL { 
    static AVLTree<Integer> gestor = new AVLTree<>(); 
    static void insertarTicket(int id) { 
        try { 

            System.out.println(" Agregando Ticket # " + id); 
            gestor.insert(id); 
            gestor.printTree(); 
        } catch (ItemDuplicated e) { 
            System.out.println(" Ocurrio un error " + e.getMessage()); 

        } 
    } 

  

    static void buscarTicket(int id) { 
        System.out.println("Buscando Ticket " + id + " → " 
                + (gestor.search(id) ? "Ticket encontrado " : "Ticket no encontrado")); 
    } 

    static void eliminarTicket(int id) { 
        System.out.println("Eliminando Ticket #" + id); 
        gestor.delete(id); 
        gestor.printTree(); 
    } 
  
    public static void main(String[] args) { 
        System.out.println("GESTOR DE TICKETS \n"); 
        System.out.println(" Agregando Tickets "); 

        for (int t : new int[]{30, 10, 20, 40, 50, 25}) { 
            insertarTicket(t); 
            System.out.println(); 
        } 

        System.out.println("Buscando los tickets: \n"); 
        buscarTicket(20); 
        buscarTicket(60); 

        System.out.println("\n Recorrido InOrden"); 
        gestor.inOrder(); 
        
        System.out.println("\n Eliminando Tickets"); 
        for (int t : new int[]{10, 40, 30}) { 

            eliminarTicket(t); 
            System.out.println(); 

        } 
        
        System.out.println(" Árbol final "); 
        gestor.printTree(); 
        System.out.println("Inorden:"); gestor.inOrder(); 
        System.out.println("Altura: " + gestor.height()); 

    } 

} 