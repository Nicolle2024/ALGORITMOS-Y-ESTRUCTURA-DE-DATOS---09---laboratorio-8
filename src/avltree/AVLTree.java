package avltree;

import exceptions.ItemDuplicated;

public class AVLTree<E extends Comparable<E>> extends BSTree<E> {

    class NodeAVL extends Node<E> {
        protected int bf;

        public NodeAVL(E data) {
            super(data);
            this.bf = 0;
        }

        @Override
        public String toString() {
            return data + "(bf=" + bf + ")";
        }
    }

    private boolean height;

    // ---- INSERT ----

    @Override
    public void insert(E x) throws ItemDuplicated {
        this.height = false;
        root = insert(x, (NodeAVL) root);
    }

    protected Node<E> insert(E x, NodeAVL node) throws ItemDuplicated {
        NodeAVL fat = node;

        if (node == null) {
            this.height = true;
            fat = new NodeAVL(x);
        } else {
            int resC = node.data.compareTo(x);
            if (resC == 0) throw new ItemDuplicated(x + " ya existe en el árbol.");

            // Insertar por la DERECHA
            if (resC < 0) {
                fat.right = insert(x, (NodeAVL) node.right);
                if (this.height) {
                    switch (fat.bf) {
                        case -1: 
                            fat.bf = 0;  
                            this.height = false;
                            break;
                        case  0: 
                            fat.bf = 1;  
                            this.height = true;  
                            break;
                        case  1: 
                            fat = balanceToLeft(fat); 
                            this.height = false; 
                            break;
                    }
                }
            }
            // Insertar por la IZQUIERDA
            else {
                fat.left = insert(x, (NodeAVL) node.left);
                if (this.height) {
                    switch (fat.bf) {
                        case  1: 
                            fat.bf = 0;  
                            this.height = false; 
                            break;
                        case  0: 
                            fat.bf = -1; 
                            this.height = true;  
                            break;
                        case -1: 
                            fat = balanceToRight(fat); 
                            this.height = false; 
                            break;
                    }
                }
            }
        }
        return fat;
    }

    // ---- BALANCE TO LEFT (bf = 2) ----
    private NodeAVL balanceToLeft(NodeAVL node) {
        NodeAVL hijo = (NodeAVL) node.right;
        switch (hijo.bf) {
            case 1:
                node.bf = 0; 
                hijo.bf = 0;
                node = rotateSL(node);
                break;
            case -1:
                NodeAVL nieto = (NodeAVL) hijo.left;
                switch (nieto.bf) {
                    case -1: node.bf = 0; hijo.bf =  1; break;
                    case  0: node.bf = 0; hijo.bf =  0; break;
                    case  1: node.bf =-1; hijo.bf =  0; break;
                }
                nieto.bf = 0;
                node.right = rotateSR(hijo);
                node = rotateSL(node);
                break;
            case 0:
                node.bf = 1; 
                hijo.bf = -1;
                node = rotateSL(node);
                break;
        }
        return node;
    }

    // ---- BALANCE TO RIGHT (bf = -2) ----
    private NodeAVL balanceToRight(NodeAVL node) {
        NodeAVL hijo = (NodeAVL) node.left;
        switch (hijo.bf) {
            case -1:
                node.bf = 0; 
                hijo.bf = 0;
                node = rotateSR(node);
                break;
            case 1:
                NodeAVL nieto = (NodeAVL) hijo.right;
                switch (nieto.bf) {
                    case  1: node.bf = 0; hijo.bf = -1; break;
                    case  0: node.bf = 0; hijo.bf =  0; break;
                    case -1: node.bf = 1; hijo.bf =  0; break;
                }
                nieto.bf = 0;
                node.left = rotateSL(hijo);
                node = rotateSR(node);
                break;
            case 0:
                node.bf = -1; 
                hijo.bf = 1;
                node = rotateSR(node);
                break;
        }
        return node;
    }

    // ---- RSL ----
    private NodeAVL rotateSL(NodeAVL node) {
        NodeAVL p = (NodeAVL) node.right;
        node.right = p.left;
        p.left = node;
        return p;
    }

    // ---- RSR ----
    private NodeAVL rotateSR(NodeAVL node) {
        NodeAVL p = (NodeAVL) node.left;
        node.left = p.right;
        p.right = node;
        return p;
    }

    // ---- DELETE con rebalanceo ----
    @Override
    public void delete(E x) {
        this.height = false;
        root = deleteAVL(x, (NodeAVL) root);
    }

    private NodeAVL deleteAVL(E x, NodeAVL node) {
        if (node == null) { 
            System.out.println(x + " no existe."); 
            return null; 
        }
        int cmp = x.compareTo(node.data);

        if (cmp < 0) {
            node.left = deleteAVL(x, (NodeAVL) node.left);
            if (this.height) {
                switch (node.bf) {
                    case -1: node.bf = 0; break;
                    case  0: node.bf = 1; this.height = false; break;
                    case  1: node = balanceToLeft(node); break;
                }
            }
        } else if (cmp > 0) {
            node.right = deleteAVL(x, (NodeAVL) node.right);
            if (this.height) {
                switch (node.bf) {
                    case  1: node.bf = 0; break;
                    case  0: node.bf = -1; this.height = false; break;
                    case -1: node = balanceToRight(node); break;
                }
            }
        } else {
            if (node.left == null && node.right == null) { this.height = true; return null; }
            if (node.left == null) { this.height = true; return (NodeAVL) node.right; }
            if (node.right == null) { this.height = true; return (NodeAVL) node.left; }
            
            NodeAVL succ = (NodeAVL) minNode(node.right);
            node.data = succ.data;
            node.right = deleteAVL(succ.data, (NodeAVL) node.right);
            if (this.height) {
                switch (node.bf) {
                    case  1: node.bf = 0; break;
                    case  0: node.bf = -1; this.height = false; break;
                    case -1: node = balanceToRight(node); break;
                }
            }
        }
        return node;
    }
}