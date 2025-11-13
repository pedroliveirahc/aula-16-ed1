import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class PalindromoDeque {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine().toLowerCase().replaceAll("\\s+", "");

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : palavra.toCharArray()) {
            deque.addLast(c);
        }

        boolean ehPalindromo = true;

        while (deque.size() > 1) {
            char primeiro = deque.removeFirst();
            char ultimo = deque.removeLast();

            if (primeiro != ultimo) {
                ehPalindromo = false;
                break;
            }
        }

        if (ehPalindromo) {
            System.out.println("É um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo.");
        }

        sc.close();
    }
}
