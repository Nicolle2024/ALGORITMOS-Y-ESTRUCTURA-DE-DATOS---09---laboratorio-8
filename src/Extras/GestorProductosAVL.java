package Extras;
 
import avltree.AVLTree;
import exceptions.ItemDuplicated;
 
public class GestorProductosAVL {
 
    static AVLTree<Integer> almacen = new AVLTree<>();
 
    static void agregar(int cod) {
        try {
            almacen.insert(cod);
            System.out.println("Producto #" + cod + " agregado correctamente.");
        } catch (ItemDuplicated e) {
            System.out.println("No se pudo agregar: " + e.getMessage());
        }
    }
 
    static void buscar(int cod) {
        System.out.println("Buscando producto #" + cod + ": " + (almacen.search(cod) ? "sí está en el almacén" : "no se encontró"));
    }
 
    static void retirar(int cod) {
        System.out.print("Eliminando producto #" + cod + "... ");
        almacen.delete(cod);
        System.out.println("listo.");
    }
 
    public static void main(String[] args) {
 
        System.out.println("=== GESTIÓN DE PRODUCTOS CON AVL ===\n");
        int[] codigos = {105, 50, 200, 30, 80, 150, 250, 20, 40, 60, 90};
        System.out.println("Primero se van a registrar los productos:");
        for (int c : codigos) {
            agregar(c);
        }
 
        System.out.println("\nInventario en orden:");
        almacen.inOrder();
 
        System.out.println("\nAsí se ve el árbol:");
        almacen.printTree();
 
        System.out.println("Altura del árbol: " + almacen.height());
 
        System.out.println("\nAhora voy a hacer algunas búsquedas:");
        buscar(80);
        buscar(999);
        buscar(150);
 
        System.out.println("\nAhora se van a eliminar algunos productos:");
 
        retirar(30);
        retirar(200);
        retirar(105);
 
        System.out.println("\nInventario actualizado:");
        almacen.inOrder();
        almacen.printTree();
 
        System.out.println("\nRespuestas:");
        System.out.println("Q2: inOrder recorre primero izquierda, luego raíz y después derecha, por eso sale ordenado.");
        System.out.println("Q3: search() solo dice si existe o no el valor en el árbol.");
    }
}
