package flamingo.java.aprendendo.basico;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PrimeiroExercicio{

    public static void main(String[] args) {
String nome = "Isaac";
LocalDateTime agora = LocalDateTime.now();
DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
String endereco = "Rua Alipio Batista Pinto";
float salario = 1800;
LocalDate dataAtual = LocalDate.now();

System.out.printf("Eu %s estou morando no endereço %s e confirmo meu salario de %.2f na data de %s", nome,endereco,salario, agora.format(formato));
    }
}
