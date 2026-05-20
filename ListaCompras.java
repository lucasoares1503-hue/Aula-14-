import java.util.ArrayList;
import java.util.Scanner;

public class ListaCompras {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n1. Adicionar | 2. Listar | 3. Remover | 4. Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Item: ");
                    lista.add(scanner.nextLine());
                    break;
                case 2:
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println(i + ". " + lista.get(i));
                    }
                    break;
                case 3:
                    System.out.print("Índice: ");
                    int indice = scanner.nextInt();
                    lista.remove(indice);
                    break;
            }
        } while (opcao != 4);

        scanner.close();
    }
}