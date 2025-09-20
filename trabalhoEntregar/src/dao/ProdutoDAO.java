import java.util.ArrayList;


public class ProdutoDAO {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void inserir(Produto produto) {
        produtos.add(produto);
        System.out.println("\n Produto adicionado com sucesso!");
    }

    public ArrayList<Produto> listar() {
        return produtos;
    }

    public Produto buscarPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean excluir(int id) {
        Produto produto = buscarPorId(id);
        if (produto != null) {
            produtos.remove(produto);
            return true;
        }
        return false;
    }
}
