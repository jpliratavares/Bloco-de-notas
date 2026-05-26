import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Anotacao {
    public static void main(String[] args) {
        LocalDate localdate = LocalDate.now();
        UUID uuid = UUID.randomUUID();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva o texto da sua anotação!: ");
        String textoNotacao = scanner.nextLine();
        String id = uuid.toString();
        System.out.println("Sua anotação é: " + textoNotacao);
        System.out.println("A data da sua notação é:" + localdate );
        System.out.println("O id unico da sua notação é " + id);
    }
}