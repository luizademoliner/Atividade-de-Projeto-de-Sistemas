public class Main {
    public static void main(String[] args) {

        // Criando o estoque
        Estoque estoque = new Estoque();

        // Criando produtos
        Produto p1 = new Produto("Mouse", 80.0);
        Produto p2 = new Produto("Teclado", 150.0);
        Produto p3 = new Produto("Monitor", 900.0);

        // Adicionando produtos ao estoque
        estoque.adicionaProdutos(p1);
        estoque.adicionaProdutos(p2);
        estoque.adicionaProdutos(p3);

        // Listando produtos
        System.out.println("Lista de produtos:");
        estoque.listarProdutos();

        // Buscando produto
        System.out.println("\nBusca de produto:");
        estoque.buscarProduto("Teclado");

        // Produto mais caro
        System.out.println("\nProduto mais caro:");
        estoque.encontrarProdutoMaisCaro();
    }
}