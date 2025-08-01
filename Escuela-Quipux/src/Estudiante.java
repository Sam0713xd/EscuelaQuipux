import java.util.Scanner;

public class Estudiante extends Persona {

    public static void hacerTarea() {
        System.out.println("Según el autor, ¿cuál es la diferencia principal entre conocimiento y opinión?\n" +
                "\n" +
                "1. El conocimiento siempre es correcto y la opinión no.\n" +
                "2. La opinión se basa en la lógica, el conocimiento no.\n" +
                "3. El conocimiento requiere justificación; la opinión no necesariamente.\n" +
                "4. La opinión es compartida por todos, el conocimiento es individual.\n" +
                "\n");
    }

    static void estudiar() {
        System.out.println("En muchas ocasiones, las personas confunden conocimiento con opinión." +
                " Aunque ambas surgen de procesos mentales, el conocimiento se construye a partir de pruebas," +
                " argumentos y validaciones compartidas por una comunidad. En cambio, la opinión puede ser el" +
                " producto de una intuición o creencia personal, sin necesidad de justificación. Esta confusión" +
                " se vuelve peligrosa cuando las opiniones sin fundamento intentan ocupar el lugar del" +
                " conocimiento, especialmente en asuntos públicos.");
    }
}
