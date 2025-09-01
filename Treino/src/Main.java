import java.time.OffsetDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        var yearBase = OffsetDateTime.now().getYear();

        System.out.print("Informe seu nome: ");
        var name = scanner.next();
        System.out.print("Informe seu ano de nascimento: ");
        var year = scanner.nextInt();
        var age = yearBase - year;

        System.out.printf("Ólá %s sua idade é: %s \n", name, age);
    }

}