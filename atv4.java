public class Produto {
    private String nome;
    private int quantidadeEmEstoque;

    // Construtor (exige apenas o nome, quantidade começa em 0)
    public Produto(String nome) {
        this.nome = nome;
        this.quantidadeEmEstoque = 0;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Setter com validação
    public void setQuantidadeEmEstoque(int novaQuantidade) {
        if (novaQuantidade >= 0) {
            this.quantidadeEmEstoque = novaQuantidade;
        } else {
            System.out.println("Erro: Quantidade em estoque não pode ser negativa");
        }
    }
}