public class Aluno {
    private String nome;
    private double nota;

    // Construtor
    public Aluno(String nome, double nota) {
        this.nome = nome;
        // Aplica a mesma validação no construtor para garantir a consistência do objeto
        if (nota >= 0.0 && nota <= 10.0) {
            this.nota = nota;
        } else {
            this.nota = 0.0; // Define um valor padrão seguro caso a nota inicial seja inválida
            System.out.println("Nota inválida fornecida no construtor. Definida como 0.0.");
        }
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getNota() {
        return nota;
    }

    // Setter com validação
    public void setNota(double novaNota) {
        if (novaNota >= 0.0 && novaNota <= 10.0) {
            this.nota = novaNota;
        } else {
            System.out.println("Nota inválida");
        }
    }
}