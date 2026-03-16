import java.util.ArrayList;
import java.util.List;

public class Memoria implements RepositorioProduto {

    private List<Produto> bancoSimulado = new ArrayList<>();

    @Override
    public void inserir(Produto produto) {
        System.out.println("Inserindo no banco...");
        bancoSimulado.add(produto);
    }

    @Override
    public List<Produto> listar() {
        System.out.println("Listando do banco...");
        return bancoSimulado;
    }

    @Override
    public Produto buscarPorId(int id) {
        for (Produto p : bancoSimulado) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void remover(int id) {
        bancoSimulado.removeIf(p -> p.getId() == id);
    }
}