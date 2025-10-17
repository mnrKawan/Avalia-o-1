import java.util.Scanner;

public class AtividadesJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n==============================");
            System.out.println("        MENU DE OPÇÕES");
            System.out.println("==============================");
            System.out.println("1 - Sistema Escolar (Notas)");
            System.out.println("2 - Conversão de Temperatura");
            System.out.println("0 - Sair");
            System.out.println("==============================");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    sistemaEscolar(sc);
                    break;
                case 2:
                    conversaoTemperatura(sc);
                    break;
                case 0:
                    System.out.println("\nEncerrando o programa...");
                    break;
                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        sc.close();
    }

    // =============================
    // ATIVIDADE 01 - Sistema Escolar
    // =============================
    public static void sistemaEscolar(Scanner sc) {
        double[] notas = new double[8];

        System.out.println("\n--- SISTEMA ESCOLAR ---");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        double b1 = (notas[0] + notas[1]) / 2;
        double b2 = (notas[2] + notas[3]) / 2;
        double b3 = (notas[4] + notas[5]) / 2;
        double b4 = (notas[6] + notas[7]) / 2;

        double s1 = (b1 + b2) / 2;
        double s2 = (b3 + b4) / 2;
        double mediaFinal = (s1 + s2) / 2;

        System.out.println("\nResultados:");
        System.out.printf("1º Bimestre: %.1f%n", b1);
        System.out.printf("2º Bimestre: %.1f%n", b2);
        System.out.printf("1º Semestre: %.1f%n", s1);
        System.out.println("--------------------------");
        System.out.printf("3º Bimestre: %.1f%n", b3);
        System.out.printf("4º Bimestre: %.1f%n", b4);
        System.out.printf("2º Semestre: %.1f%n", s2);
        System.out.println("--------------------------");
        System.out.printf("Média Final: %.1f%n", mediaFinal);
    }

    // ====================================
    // ATIVIDADE 02 - Conversão Temperatura
    // ====================================
    public static void conversaoTemperatura(Scanner sc) {
        System.out.println("\n--- CONVERSÃO DE TEMPERATURA ---");
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("\nResultados:");
        System.out.printf("Temperatura em Celsius: %.2f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);
    }
}
