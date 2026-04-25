public class Pila {
    private String[] elementos;   // Array interno para almacenar
    private int tope;             // Índice del elemento superior
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new String[capacidad];
        this.tope = -1;  // -1 indica pila vacía
    }

    // push – Agregar en el tope – O(1)
    public boolean push(String elemento) {
        if (tope == capacidad - 1) {
            System.out.println("Pila llena (Stack Overflow)");
            return false;
        }
        tope++;
        elementos[tope] = elemento;
        System.out.println(elemento + "apilado.");
        return true;
    }

    // pop – Quitar el tope – O(1)
    public String pop() {
        if (isEmpty()) {
            System.out.println("Pila vacía (Stack Underflow)");
            return null;
        }
        String elemento = elementos[tope];
        elementos[tope] = null; // Limpieza de referencia
        tope--;
        return elemento;
    }

    // peek – Mirar el tope sin quitar – O(1)
    public String peek() {
        if (isEmpty()) return null;
        return elementos[tope];
    }

    public boolean isEmpty() { return tope == -1; }
    public int tamanio()     { return tope + 1; }

    // Metodo mostrar

    public void mostrar() {
    if (isEmpty()) {
        System.out.println("La pila está vacía.");
        return;
    }
    System.out.println("--- Contenido de la Pila (Tope a Base) ---");
    for (int i = tope; i >= 0; i--) {
        System.out.println("[" + elementos[i] + "]");
    }
    System.out.println("-----------------------------------------");
    }

    // Verificar Balanceo

    public static boolean verificarBalanceo(String expresion) {
    Pila pila = new Pila(expresion.length());
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                pila.push(String.valueOf(c));
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.isEmpty()) return false;
                char tope = pila.pop().charAt(0);
                if ((c == ')' && tope != '(') || 
                    (c == ']' && tope != '[') || 
                    (c == '}' && tope != '{')) {
                    return false;
                }
            }
        }
    return pila.isEmpty();
    }

    // Invertir una cadena

    public static String invertirCadena(String texto) {
        Pila pila = new Pila(texto.length());
        for (char c : texto.toCharArray()) {
            pila.push(String.valueOf(c));
        }
        StringBuilder invertida = new StringBuilder();
        while (!pila.isEmpty()) {
            invertida.append(pila.pop());
        }
        return invertida.toString();
    }

    //Calculadora post fija

    public static int evaluarPostfija(String expresion) {
        // Dividimos la cadena por espacios para obtener números y operadores
        String[] tokens = expresion.split(" ");
    
        // Creamos una pila con capacidad suficiente
        Pila pila = new Pila(tokens.length);

        for (String t : tokens) {
            // Verificamos si el token es un número (incluyendo negativos)
            if (t.matches("-?\\d+")) {
                pila.push(t);
            } else {
                // Es un operador: sacamos los dos últimos valores
                // Nota: El orden importa en resta y división
                int valB = Integer.parseInt(pila.pop());
                int valA = Integer.parseInt(pila.pop());
                int resultado = 0;

                switch (t) {
                    case "+": resultado = valA + valB; break;
                    case "-": resultado = valA - valB; break;
                    case "*": resultado = valA * valB; break;
                    case "/": resultado = valA / valB; break;
                 }
                // El resultado vuelve a la pila
                pila.push(String.valueOf(resultado));
            }
        }
        // El último elemento en la pila es el resultado final
        return Integer.parseInt(pila.pop());
    }
    // Simulacion de historial en el navegador

    public static void simularNavegador() {
        Pila historial = new Pila(10);

        // Visitar 6 páginas (Push)
        String[] paginas = {"google.com", "youtube.com", "github.com", "stackoverflow.com", "medium.com", "reddit.com"};
    
        System.out.println("--- Navegando ---");
        for (String pag : paginas) {
            historial.push(pag);
        }

        // Ver página actual (Peek)
        System.out.println("\nPagina actual: " + historial.peek());

        // Botón Atrás (Pop) - 2 veces
        System.out.println("\nPresionando botón 'Atrás'...");
        historial.pop();
        System.out.println("Presionando botón 'Atrás'...");
        historial.pop();

        // Ver página actual después de retroceder
        System.out.println("\nPagina actual ahora es: " + historial.peek());
    
        // Ver todo el historial restante
        historial.mostrar();
    }
}
