public class Condicional {
    public static void main(String[] args) {
        int anoDeLancamento = 2022;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoPlano = "plus";

        if (anoDeLancamento >= 2022) {
            System.out.println("Lançamento que os Clientes estão gostando");
        } else {
            System.out.println("Filme antigo bom de ver");
        }

        if (incluidoNoPlano ==true && tipoPlano.equals("plus")) {
            System.out.println("Filme Liberado!");
        } else {
            System.out.println("Deve pagar o plano");
        }
    }
}
