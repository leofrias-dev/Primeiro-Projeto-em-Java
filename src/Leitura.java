import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu Filme Favorito");
        String filme = leitura.nextLine();
        System.out.println("Qual o ano de lançamento?");
        int anoDeLancamento = leitura.nextInt();
        System.out.println("Diga sua nota para o filme");
        double avaliacao = leitura.nextDouble();

        System.out.println("o nome do filme é: " + filme + ", e foi lançado em " + anoDeLancamento + ", com a nota de avaliação de " + avaliacao );
    }
}
