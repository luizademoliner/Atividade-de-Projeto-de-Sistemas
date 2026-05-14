import java.util.ArrayList;

public class Estoque {
    ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionaProdutos(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos(){
        System.out.println(produtos);
    }
    
}
