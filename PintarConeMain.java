import java.util.Scanner;

public class  PintarConeMain {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o raio do cone: ");
        double raio = scanner.nextDouble();

        System.out.print("Digite a altura do cone: ");
        double altura = scanner.nextDouble();

        System.out.print("Escolha o tipo de tinta (1, 2 ou 3): ");
        int tipo = scanner.nextInt();

        PintarCone cone = new PintarCone(raio, altura, tipo);

        System.out.println(cone);
        System.out.println("Preço total: R$ " + (cone.getLitro() * cone.getTipotinta()));

        scanner.close();
    }
}
