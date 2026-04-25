import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;

public class CadastroColaborador {

    static final double SALARIO_BASE = 2000.0;

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in).useLocale(Locale.US)) {
            ArrayList<String> colaboradores = new ArrayList<>();

            boolean rodando = true;

            do {
                Menu.exibirMenu();
                int opcao = entrada.nextInt();
                entrada.nextLine();

                switch (opcao) {
                    case 1:
                        boolean continuar;

                        do {
                            // O método faz o trabalho e nos diz se deve continuar
                            continuar = ColaboradorService.executarCadastro(entrada, colaboradores, SALARIO_BASE);
                        } while (continuar);
                        break;

                    case 2:

                        do {
                            continuar = ColaboradorService.executarCadastroComissionado(entrada, colaboradores, SALARIO_BASE);
                        } while (continuar);
                        break;

                    case 3:

                        do {
                            continuar = ColaboradorService.executarCadastroProducao(entrada, colaboradores, SALARIO_BASE);
                        } while (continuar);
                        break;

                    case 4:
                        ColaboradorService.exibirFolhaPagamento(colaboradores);
                        break;

                    case 0:
                        rodando = false;
                        System.out.println("Encerrando sistema.");
                        break;

                    default:
                        System.out.println("Opção selecionada é inválida, tente novamente.");

                }
            } while (rodando);
        }
    }
}