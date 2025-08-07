package biblioteca;

public class Biblioteca {
    public static void main(String[] args) {
        System.out.println("Bem-vindo à Biblioteca!");
        
        int quantidadeLivros = 10;
        Livro[] livros = new Livro[quantidadeLivros]; // Array para armazenar até 10 livros

        // Aqui você pode chamar o método adicionarLivro se desejar, por exemplo:
        adicionarLivro(livros, new Livro("Dom Quixote", "Miguel de Cervantes", 1605, 74.90, true));
        adicionarLivro(livros, new Livro("O Pequeno Príncipe", "Saint-Exupéry", 1943, 49.90, true));
        adicionarLivro(livros, new Livro("Vidas Secas", "Graciliano Ramos", 1938, 59.90, true));
        adicionarLivro(livros, new Livro("Um Conto de Duas Cidades", "Charles Dickens", 1859, 39.90, true));
        adicionarLivro(livros, new Livro("O Senhor dos Anéis", "Tolkien", 1954, 89.90, true));
        adicionarLivro(livros, new Livro("O Hobbit", "Tolkien", 1937, 59.90, true));
        adicionarLivro(livros, new Livro("As Crônicas de Nárnia", "C. S. Lewis", 1950, 74.90, true));
        adicionarLivro(livros, new Livro("O Código Da Vinci", "Dan Brown", 2003, 39.90, true));
        adicionarLivro(livros, new Livro("O Jogo do Anjo", "Carlos Ruiz Zafón", 2008, 59.90, true));
        adicionarLivro(livros, new Livro("O Preço da Desigualdade", "Joseph E. Stiglitz", 2012, 39.90, true));

    }

    // Método para adicionar um livro ao array
    public static void adicionarLivro(Livro[] livros, Livro livro) {
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] == null) {
                livros[i] = livro;
                break;
            }
        }
    }

    public static void buscarLivroPorTitulo(Livro[] livros, String titulo) {
        for (Livro livro : livros) {
            if (livro != null && livro.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Livro encontrado:");
                System.out.println("Título: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Ano de Publicação: " + livro.getAnoPubli());
                System.out.println("Preço: " + livro.getPreco());
                System.out.println("Disponível: " + (livro.isDisponivel() ? "Sim" : "Não"));
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }

    public static void listarLivros(Livro[] livros) {
        System.out.println("Lista de Livros:");
        for (Livro livro : livros) {
            if (livro != null) {
                System.out.println("Título: " + livro.getTitulo() + ", Autor: " + livro.getAutor() +
                                   ", Ano de Publicação: " + livro.getAnoPubli() +
                                   ", Preço: " + livro.getPreco() +
                                   ", Disponível: " + (livro.isDisponivel() ? "Sim" : "Não"));
            }
        }
    }

    public static void valorTotalBiblioteca(Livro[] livros) {
        double total = 0;
        for (Livro livro : livros) {
            if (livro != null) {
                total += livro.getPreco();
            }
        }
        System.out.println("Valor total da biblioteca: " + total);
    }
}
