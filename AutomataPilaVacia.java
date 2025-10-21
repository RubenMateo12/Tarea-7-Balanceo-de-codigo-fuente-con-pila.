import java.util.Stack;
import java.util.Scanner;

public class AutomataPilaVacia {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Verificador de Balanceo de Llaves con Autómata de Pila Vacía ===");
        System.out.println("Ingresa el código fuente en Java (sin comillas):");
        String codigo = sc.useDelimiter("\\Z").next(); // Lee todo el texto de entrada

        if (verificarBalanceo(codigo)) {
            System.out.println("\n✅ El código está correctamente balanceado.");
        } else {
            System.out.println("\n❌ El código NO está balanceado.");
        }

        sc.close();
    }

    public static boolean verificarBalanceo(String codigo) {
        Stack<Character> pila = new Stack<>();

        // Recorremos el código carácter por carácter
        for (int i = 0; i < codigo.length(); i++) {
            char c = codigo.charAt(i);

            // Si encontramos una llave de apertura, la apilamos
            if (c == '{') {
                pila.push(c);
            }
            // Si encontramos una llave de cierre, verificamos la pila
            else if (c == '}') {
                // Si la pila está vacía, hay un cierre sin apertura
                if (pila.isEmpty()) {
                    System.out.println("Error: llave '}' sin pareja en la posición " + i);
                    return false;
                } else {
                    pila.pop(); // Extraemos la llave correspondiente
                }
            }
        }

        // Si la pila queda vacía al final, está balanceado
        if (pila.isEmpty()) {
            return true;
        } else {
            System.out.println("Error: falta cerrar una o más llaves '{'.");
            return false;
        }
    }
}
