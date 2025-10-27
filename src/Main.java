import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main() {

        criarCarros();

    }


    public static void criarCarros () {

        Scanner sc = new Scanner(System.in);

        int quantidadeCarros = 0;

        while (true) {

            System.out.println("Insira a quantidade de carros a serem criados(Máximo de 50)");
            System.out.print("ou digite 0 para sair: ");
            quantidadeCarros = sc.nextInt();
            sc.nextLine();

            if (quantidadeCarros > 50 || quantidadeCarros < 0) {

                System.out.println("Quantidade Inválida! Tente novamente.");
                System.out.println();


            } else if (quantidadeCarros == 0) {

                return;

            }else {

                System.out.println();
                break;

            }
        }

        ArrayList<Carro> listaDeCarros = new ArrayList<Carro>();

        double soma = 0;

        for (int i = 0; i < quantidadeCarros; i++) {


            System.out.print("Insira o modelo do carro " + (i + 1) + ": ");
            String modelo = sc.nextLine();

            System.out.print("Insira o valor do carro " + (i + 1) + ": ");
            float preco = sc.nextFloat();
            soma += preco;
            sc.nextLine();

            System.out.print("Insira o ano de fabricaçãodo carro " + (i + 1) + ": ");
            int fabricacao = sc.nextInt();
            sc.nextLine();

            listaDeCarros.add(new Carro(modelo,preco,fabricacao));

            System.out.println();

        }

        for (int i = 0; i < quantidadeCarros; i++) {

            System.out.println("Modelo " + (i + 1) + ": " + listaDeCarros.get(i).modelo + " (" + listaDeCarros.get(i).fabricacao + ").");

        }

        System.out.println("Quantidade total de carros criados: " + listaDeCarros.size());
        System.out.println("A soma do valor de todos os carros é de: " + soma);

        sc.close();
    }

}
