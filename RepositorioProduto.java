import java.util.List;

public interface RepositorioProduto {

    void inserir(Produto produto);

    List<Produto> listar();

    Produto buscarPorId(int id);

    void remover(int id);
}