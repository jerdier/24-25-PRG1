import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

public class PiedraPapelTijera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        List<String> elementosDisponibles = Arrays.asList("piedra", "papel", "tijera");
        
        String textoOpciones = String.join(", ", elementosDisponibles);

        System.out.println("¡Bienvenido al juego de Piedra, Papel o Tijera!");
        System.out.println("Elige una opción: " + textoOpciones + ".");

        String jugadaUsuario = scanner.nextLine().toLowerCase();

        while (!elementosDisponibles.contains(jugadaUsuario)) {
            System.out.println("Opción no válida. Por favor elige: " + textoOpciones + ".");
            jugadaUsuario = scanner.nextLine().toLowerCase();
        }

        int jugadaComputadoraIndex = random.nextInt(elementosDisponibles.size());
        String jugadaComputadora = elementosDisponibles.get(jugadaComputadoraIndex);

        System.out.println("La computadora eligió: " + jugadaComputadora);

        if (jugadaUsuario.equals(jugadaComputadora)) {
            System.out.println("¡Es un empate!");
        } else if ((jugadaUsuario.equals("piedra") && jugadaComputadora.equals("tijera")) ||
                (jugadaUsuario.equals("papel") && jugadaComputadora.equals("piedra")) ||
                (jugadaUsuario.equals("tijera") && jugadaComputadora.equals("papel"))) {
            System.out.println("¡Ganaste!");
        } else {
            System.out.println("¡Perdiste!");
        }

        scanner.close();
    }
}
