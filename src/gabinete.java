import java.io.*;
import java.util.*;
import javax.swing.JOptionPane;

public class gabinete {
    // 1. O nosso "Banco de Dados" (A estante de fichas)
    private ArrayList<Liderancas> listaLiderancas;

    // 2. Construtor: Abre o gabinete com a lista pronta para uso
    public gabinete() {
        this.listaLiderancas = new ArrayList<>();
    }

    // 3. Metodo para SALVAR uma nova ficha na estante
    public void cadastrarliderancas(Liderancas nova) {
        this.listaLiderancas.add(nova);
    }

    // 4. Metodo para MOSTRAR todas as fichas cadastradas
    public void listarTudo() {
        // Se a lista estiver vazia, avisamos o usuário
        if (this.listaLiderancas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "O banco de dados está vazio!");
            return;
        }

        // Percorre a lista e usa o HTML que você criou em Liderancas.java
        for (Liderancas l : listaLiderancas) {
            JOptionPane.showMessageDialog(null, l.gerarFichaHTML());
        }
    }

    // 5. Metodo para BUSCAR uma pessoa específica pelo nome
    // IMPORTANTE: O 'public' aqui resolve aquele erro que você teve!
    public void buscarPorNome(String nomeBusca) {
        boolean encontrou = false;

        for (Liderancas lideranca : listaLiderancas) {
            // Usamos o Equals para comparar o que o usuário digitou com o que está na ficha
            if (lideranca.getNome().equalsIgnoreCase(nomeBusca)) {
                JOptionPane.showMessageDialog(null, lideranca.gerarFichaHTML());
                encontrou = true;
                break; // Se achou, para de procurar para poupar esforço
            }
        }


        // Se o laço FOR terminar e o 'encontrou' continuar false...
        if (!encontrou) {
            JOptionPane.showMessageDialog(null, "Liderança '" + nomeBusca + "' não encontrada.");
        }
    }

    public void buscarPorBairro(String bairroBusca) {
        boolean encontrou = false;
        for (Liderancas lideranca : listaLiderancas) {
            if (lideranca.getBairro().equalsIgnoreCase(bairroBusca)) {
                JOptionPane.showMessageDialog(null, lideranca.gerarFichaHTML());
                encontrou = true;
                break;
            }
        }
    }
}