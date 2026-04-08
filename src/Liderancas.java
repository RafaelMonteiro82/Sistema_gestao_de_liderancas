public class Liderancas {
    // Atributos privados
    private String nome;
    private String bairro;
    private int quantidadePedidos;

    // 1. Metodo Construtor (Apenas para dar os valores iniciais)
    public Liderancas(String nome, String bairro) {
        this.nome = nome;
        this.bairro = bairro;
        this.quantidadePedidos = 0;
    } // <-- ESSA CHAVE FECHA O CONSTRUTOR

    // 2. Metodo de Ação (Apenas para aumentar os pedidos)
    public void adicionarPedido() {
        this.quantidadePedidos++;
    }
    public String getNome() {
        return this.nome;
    }

    public String getBairro() {
        return this.bairro;
    }

    // 3. Metodo de Interface (O seu Recibo HTML)
    // ELE FICA FORA DO CONSTRUTOR!
    public String gerarFichaHTML() {
        return "<html><body style='width: 180px; font-family: sans-serif;'>"
                + "<h2 style='color: #2e67ff; text-align: center;'>Ficha da Liderança</h2>"
                + "<hr color='#eeeeee'>"
                + "<p><b>Nome:</b> " + this.nome + "</p>"
                + "<p><b>Bairro:</b> " + this.bairro + "</p>"
                + "<p><b>Pedidos:</b> <span style='color: green;'>" + this.quantidadePedidos + "</span></p>"
                + "</body></html>";
    }
} // <-- ESSA CHAVE FECHA A CLASSE TODA