package MyExercises;

import java.sql.SQLOutput;

public class Operators {

    public static void main(String[] args) {

        // Operadores

        // Aritméticos

        var a = 5;
        var b = 3;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        // Asignación

        // El operador de asignación '=' es el más habitual
        a = b;
        System.out.println(a);

        a = b * 2;
        System.out.println(a);

        // Operadores de asignación directa
        a += 1; // a = a + 1
        System.out.println(a);

        a -= 1;
        System.out.println(a);
        a *= 2;
        System.out.println(a);
        a /= 2;
        System.out.println(a);
        a %= 2;
        System.out.println(a);

        // Comparación (Relacionales)

        System.out.println(a == b); // a = 0 y b = 3 --> FALSE
        System.out.println(a == 0); // TRUE
        System.out.println(a != b); // TRUE
        System.out.println(a > b); // FALSE
        System.out.println(a >= b); // FALSE
        System.out.println(a < b); // TRUE
        System.out.println(a <= b); // TRUE

        // Lógicos (combinar expresiones booleanas)

        // Y (AND)
        System.out.println("------------");
        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        System.out.println(3 > 2 && 5 == 2); // FALSE

        // O (OR)
        System.out.println("------------");
        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);

        System.out.println(3 > 2 || 5 == 2); // TRUE

        // NO (NOT)
        System.out.println("------------");
        System.out.println(!true);
        System.out.println(!false);

        System.out.println(!(3 > 2 || 5 == 2)); // FALSE

        // Unarios
        System.out.println("------------");

        // Podemos cambiar el signo de la variable
        System.out.println(+b);
        System.out.println(-b);

        // Operadores de incremento
        // Primero le suma 1 a b y después lo imprime (imprime b = 4)
        System.out.println(++b);
        // Primer imprime el valor de b y después le suma 1 (b = 5, pero imprime b = 4)
        System.out.println(b++);
        // Aquí comprobamos que b = 5
        System.out.println(b);

        // Operadores de decremento
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(b);
    }
}
