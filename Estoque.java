import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Estoque {
    ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionaProdutos(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos(){
        System.out.println(produtos);
    }

    public void buscarProduto(String nome) {
        for(int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().equals(nome)) {
                System.out.println("Produto encontrado: " + produtos.get(i));                
            }
                System.out.println("Produto NÃO encontrado");    
        }
    }

    public void encontrarProdutoMaisCaro() {
        Produto produtoMaisCaro = new Produto ("nome", 0);
        for(int i = 0; i < produtos.size(); i ++) {
            if (produtos.get(i).getPreco() > produtoMaisCaro.getPreco()) {
                produtoMaisCaro = produtos.get(i);                 
            }
        }
        System.out.println("O produto mais caro do Estoque é : " + produtoMaisCaro);
    }
    
}
