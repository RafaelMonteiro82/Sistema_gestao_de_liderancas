import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        // 1. Ligamos o motor do banco de dados (A estante de arquivos)
        gabinete meuGabinete = new gabinete();

        while (true) {
            // 2. Criamos as opções do Menu Principal
            Object[] opcoes = {
                    "Cadastrar Liderança",
                    "Listar Todas",
                    "Buscar por Nome",
                    "Buscar por Bairro",
                    "Sair"
            };

            Object escolha = JOptionPane.showInputDialog(null, "Painel de Controle - Gabinete Digital",
                    "Sistema de Gestão", JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            // Trava de segurança: Se cancelar ou escolher Sair
            if (escolha == null || escolha.equals("Sair")) {
                JOptionPane.showMessageDialog(null, "Sistema encerrado com sucesso.");
                break;
            }

            // --- LÓGICA DAS OPÇÕES ---

            if (escolha.equals("Cadastrar Liderança")) {
                String nome = JOptionPane.showInputDialog("Digite o nome da liderança:");
                if (nome == null) continue;

                String bairro = JOptionPane.showInputDialog("Digite o bairro de atuação:");
                if (bairro == null) continue;

                // Criamos o objeto (A ficha)
                Liderancas nova = new Liderancas(nome, bairro);

                // Salvamos no Gabinete
                meuGabinete.cadastrarliderancas(nova);

                JOptionPane.showMessageDialog(null, "Liderança " + nome + " cadastrada!");

            } else if (escolha.equals("Listar Todas")) {
                // Chama o motor para percorrer o ArrayList todo
                meuGabinete.listarTudo();

            } else if (escolha.equals("Buscar por Nome")) {
                String busca = JOptionPane.showInputDialog("Qual nome deseja pesquisar?");
                if (busca != null) {
                    meuGabinete.buscarPorNome(busca);
                }

            } else if (escolha.equals("Buscar por Bairro")) {
                String bairroBusca = JOptionPane.showInputDialog("Qual bairro deseja filtrar?");
                if (bairroBusca != null) {
                    // Note que este metodo precisa estar criado no seu Gabinete.java
                    meuGabinete.buscarPorBairro(bairroBusca);
                }
            }
        }
    }
}