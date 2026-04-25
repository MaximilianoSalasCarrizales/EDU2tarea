

public class EjerciciosPila {

    // EJERCICIO 1: Validar paréntesis balanceados
    static boolean parentesisBalanceados(String expr) throws PosicionIlegalException {
        Pila<Character> pila = new Pila<>();

        for (char c : expr.toCharArray()) {
            if (c == '(') {
                pila.push(c);
            } else if (c == ')') {
                if (pila.esVacia()) return false;
                pila.pop();
            }
        }

        return pila.esVacia();
    }

    // EJERCICIO 2: Editor con Undo/Redo
    static Pila<String> pilaUndo = new Pila<>();
    static Pila<String> pilaRedo = new Pila<>();
    static String contenido = "";

    static void escribir(String texto) throws PosicionIlegalException {
        pilaUndo.push(contenido);
        while (!pilaRedo.esVacia()) pilaRedo.pop();
        contenido += texto;
        System.out.println("Escribir: " + contenido);
    }

    static void deshacer() throws PosicionIlegalException {
        if (pilaUndo.esVacia()) {
            System.out.println("Nada que deshacer");
            return;
        }
        pilaRedo.push(contenido);
        contenido = pilaUndo.pop();
        System.out.println("Undo: " + contenido);
    }

    static void rehacer() throws PosicionIlegalException {
        if (pilaRedo.esVacia()) {
            System.out.println("Nada que rehacer");
            return;
        }
        pilaUndo.push(contenido);
        contenido = pilaRedo.pop();
        System.out.println("Redo: " + contenido);
    }

    // EJERCICIO 3: Historial de navegación
    static Pila<String> historialAtras    = new Pila<>();
    static Pila<String> historialAdelante = new Pila<>();
    static String paginaActual = null;

    static void visitar(String url) throws PosicionIlegalException {
        if (paginaActual != null) historialAtras.push(paginaActual);
        while (!historialAdelante.esVacia()) historialAdelante.pop();
        paginaActual = url;
        System.out.println("Visitar: " + url);
    }

    static void atras() throws PosicionIlegalException {
        if (historialAtras.esVacia()) {
            System.out.println("No hay paginas anteriores");
            return;
        }
        historialAdelante.push(paginaActual);
        paginaActual = historialAtras.pop();
        System.out.println("Atras: " + paginaActual);
    }

    static void adelante() throws PosicionIlegalException {
        if (historialAdelante.esVacia()) {
            System.out.println("No hay paginas siguientes");
            return;
        }
        historialAtras.push(paginaActual);
        paginaActual = historialAdelante.pop();
        System.out.println("Adelante: " + paginaActual);
    }

    public static void main(String[] args) throws PosicionIlegalException {

        // --- Ejercicio 1 ---
        System.out.println("=== Parentesis balanceados ===");
        System.out.println("(3 + 4) * 2  -> " + parentesisBalanceados("(3 + 4) * 2"));
        System.out.println("(3 + 4 * 2   -> " + parentesisBalanceados("(3 + 4 * 2"));
        System.out.println(")(2 + 3)     -> " + parentesisBalanceados(")(2 + 3)"));

        // --- Ejercicio 2 ---
        System.out.println("\n=== Editor Undo/Redo ===");
        escribir("Hola");
        escribir(", mundo");
        escribir("!");
        deshacer();
        deshacer();
        rehacer();
        escribir(" Java");

        // --- Ejercicio 3 ---
        System.out.println("\n=== Historial de navegacion ===");
        visitar("google.com");
        visitar("wikipedia.org");
        visitar("github.com");
        atras();
        atras();
        adelante();
        visitar("youtube.com");
        adelante(); // no hay
    }
}
