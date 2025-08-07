package biblioteca;

public class Livro {
    private String titulo;
    private String autor;
    private int anoPubli;
    private double preco;
    private boolean disponivel;

    

    public Livro(String titulo, String autor, int anoPubli, double preco, boolean disponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPubli = anoPubli;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public static void emprestarLivro(Livro livro) {
        if (livro.isDisponivel()) {
            livro.setDisponivel(false);
            System.out.println("Livro emprestado: " + livro.getTitulo());
        } else {
            System.out.println("Livro não disponível para empréstimo.");
        }
    }

    public static void devolverLivro(Livro livro) {
        livro.setDisponivel(true); 
    }

    public static void obterIdade(int anoAtual, Livro livro) {
        int idade = anoAtual - livro.getAnoPubli(); // Exemplo de cálculo de idade baseado no ano atual
        System.out.println("Idade do livro: " + idade + " anos");
    }

    public static void aplicarDesconto(Livro livro, double desconto) {
        double precoOriginal = livro.getPreco();
        double precoComDesconto = precoOriginal - (precoOriginal * desconto / 100);
        livro.setPreco(precoComDesconto);
        System.out.println("Preço com desconto: " + precoComDesconto);
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getAnoPubli() {
        return anoPubli;
    }
    public void setAnoPubli(int anoPubli) {
        this.anoPubli = anoPubli;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}
