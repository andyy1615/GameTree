import java.util.ArrayList;
import java.util.List;

/*
 * ================================
 * CLASE NODE
 * ================================
 * Esta clase representa un NODO del árbol de juego.
 * Cada nodo simboliza un estado del juego.
 */
class Node {

    // Valor del nodo:
    // Representa qué tan bueno o malo es este estado del juego
    int value;

    // Lista de hijos:
    // Cada hijo representa una posible jugada desde este estado
    List<Node> children;

    /*
     * Constructor de la clase Node
     * Se ejecuta cuando creamos un nuevo nodo
     */
    public Node(int value) {
        this.value = value;                  // Asignamos el valor del estado
        this.children = new ArrayList<>();   // Inicializamos la lista de hijos
    }

    /*
     * Método para agregar un hijo al nodo actual
     * Es decir, agregar una posible jugada
     */
    public void addChild(Node child) {
        children.add(child);
    }
}

/*
 * ================================
 * CLASE PRINCIPAL GameTree
 * ================================
 * Aquí se implementa el algoritmo Minimax
 * y se construye el árbol de juego.
 */
public class GameTree {

    /*
     * MÉTODO MINIMAX
     *
     * node          -> nodo actual del árbol
     * depth         -> profundidad máxima que se va a analizar
     * isMaximizing  -> indica si el turno es del jugador MAX o MIN
     */
    public static int minimax(Node node, int depth, boolean isMaximizing) {

        /*
         * CONDICIÓN DE PARADA (CASO BASE)
         *
         * Si:
         * - ya no hay más profundidad que analizar
         * - o el nodo no tiene hijos (es nodo hoja)
         *
         * Entonces devolvemos el valor del nodo
         */
        if (depth == 0 || node.children.isEmpty()) {
            return node.value;
        }

        /*
         * TURNO DEL JUGADOR MAX
         * MAX siempre intenta obtener el valor MÁS ALTO posible
         */
        if (isMaximizing) {

            // Inicializamos con el valor más pequeño posible
            int maxEval = Integer.MIN_VALUE;

            // Recorremos todos los hijos del nodo actual
            for (Node child : node.children) {

                // Llamada recursiva a minimax
                int eval = minimax(child, depth - 1, false);

                // MAX se queda con el valor mayor
                maxEval = Math.max(maxEval, eval);
            }

            // Devolvemos el mejor valor encontrado por MAX
            return maxEval;
        }

        /*
         * TURNO DEL JUGADOR MIN
         * MIN siempre intenta obtener el valor MÁS BAJO posible
         */
        else {

            // Inicializamos con el valor más grande posible
            int minEval = Integer.MAX_VALUE;

            // Recorremos todos los hijos del nodo actual
            for (Node child : node.children) {

                // Llamada recursiva a minimax
                int eval = minimax(child, depth - 1, true);

                // MIN se queda con el valor menor
                minEval = Math.min(minEval, eval);
            }

            // Devolvemos el mejor valor encontrado por MIN
            return minEval;
        }
    }

    /*
     * MÉTODO MAIN
     * Punto de inicio del programa
     */
    public static void main(String[] args) {

        /*
         * ================================
         * CREACIÓN DE NODOS HOJA
         * ================================
         * Estos nodos representan estados finales del juego.
         * Sus valores pueden ser modificados por los compañeros.
         */
        Node n1 = new Node(4);
        Node n2 = new Node(6);
        Node n3 = new Node(1);
        Node n4 = new Node(9);
        Node n5 = new Node(0);
        Node n6 = new Node(7);

        /*
         * ================================
         * CREACIÓN DE NODOS INTERMEDIOS
         * ================================
         * Estos nodos representan turnos del jugador MIN
         */
        Node min1 = new Node(0);
        Node min2 = new Node(0);
        Node min3 = new Node(0);

        // Asignamos los hijos a cada nodo MIN
        min1.addChild(n1);
        min1.addChild(n2);

        min2.addChild(n3);
        min2.addChild(n4);

        min3.addChild(n5);
        min3.addChild(n6);

        /*
         * ================================
         * NODO RAÍZ
         * ================================
         * Representa el inicio del juego
         * Este nodo pertenece al jugador MAX
         */
        Node root = new Node(0);
        root.addChild(min1);
        root.addChild(min2);
        root.addChild(min3);

        /*
         * ================================
         * CONFIGURACIÓN
         * ================================
         */
        int depth = 2;                // Profundidad máxima del análisis
        boolean isMaximizing = true;  // true = empieza MAX, false = empieza MIN

        /*
         * Ejecutamos el algoritmo Minimax
         */
        int result = minimax(root, depth, isMaximizing);

        /*
         * Mostramos el resultado final en consola
         */
        System.out.println("Mejor valor posible: " + result);
    }
}
