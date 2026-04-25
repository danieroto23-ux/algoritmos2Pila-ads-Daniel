public class Main {

    public static void main(String[] args) {
        // Tu código actual (este está bien, pero depende de lo que sigue)
        System.out.println("=== E3.1: Prueba de mostrar() ===");
        Pila p = new Pila(5);
        p.push("Elemento A");
        p.push("Elemento B");
        p.push("Elemento C");
        p.mostrar();

        System.out.println("\n=== E3.2: Verificar Balanceo ===");
        String exp1 = "({[]})";
        System.out.println("Expresión " + exp1 + " balanceada: " + verificarBalanceo(exp1));

        System.out.println("\n=== E3.3: Invertir Cadena ===");
        String ciudad = "Yopal";
        System.out.println("Invertida: " + invertirCadena(ciudad));

        System.out.println("\n=== E3.4: Calculadora Postfija ===");
        String postfija = "3 4 + 2 *"; 
        System.out.println("Resultado: " + evaluarPostfija(postfija));

        System.out.println("\n=== E3.5: Simulación de Navegador ===");
        simularNavegador();
    }

    public static boolean verificarBalanceo(String cadena) {
        // Aquí va tu lógica con Pilas para los paréntesis
        return true; 
    }

    public static String invertirCadena(String texto) {
        // Aquí usas una Pila para invertir el texto
        return new StringBuilder(texto).reverse().toString();
    }

    public static int evaluarPostfija(String expresion) {
        // Aquí va tu lógica de la calculadora
        return 2;
    }

    public static void simularNavegador() {
        // Aquí va la lógica de atrás/adelante del navegador
        System.out.println("Simulando navegador...");
    }
}