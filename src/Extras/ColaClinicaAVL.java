package Extras;
 
import avltree.AVLTree;
import exceptions.ItemDuplicated;
 
public class ColaClinicaAVL {
 
    static AVLTree<Integer> turnos = new AVLTree<>();
 
    static void registrar(int num) {
        try {
            turnos.insert(num);
            System.out.println("Turno #" + num + " registrado.");
        } catch (ItemDuplicated e) {
            System.out.println("No se pudo registrar: " + e.getMessage());
        }
    }
 
    static void buscar(int num) {
        System.out.println("Buscando turno #" + num + ": "
                + (turnos.search(num) ? "está en la cola" : "no se encontró"));
    }
 
    static void atender(int num) {
        System.out.print("Atendiendo turno #" + num + " → ");
        turnos.delete(num);
        System.out.println("listo.");
    }
 
    public static void main(String[] args) {
 
        System.out.println("=== SISTEMA DE TURNOS - CLÍNICA (AVL) ===\n");
        int[] nums = {15, 5, 25, 3, 10, 20, 30, 1, 4, 7, 12};
        System.out.println("Primero se registran los turnos:");
        for (int n : nums) {
            registrar(n);
        }
 
        System.out.println("\nTurnos en orden:");
        turnos.inOrder();
        System.out.println("\nAsí queda el árbol:");
        turnos.printTree();
        System.out.println("Raíz: no accesible directamente");
        System.out.println("Altura del árbol: " + turnos.height());
        System.out.println("\nAhora se realizan búsquedas:");
        buscar(10);
        buscar(99);
 
        System.out.println("\nAhora se atienden algunos pacientes:");
        for (int t : new int[]{1, 3, 10, 15}) {
            atender(t);
        }
 
        System.out.println("\nTurnos restantes:");
        turnos.inOrder();
        turnos.printTree();
 
        System.out.println("\nRespuestas:");
        System.out.println("Q2: AVL es más eficiente que una lista porque mantiene el árbol balanceado.");
        System.out.println("Q3: Eliminar un nodo puede ser caso hoja o con un hijo, dependiendo del turno.");
    }
}
