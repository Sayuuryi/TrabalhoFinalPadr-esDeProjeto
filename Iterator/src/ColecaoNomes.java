import java.util.ArrayList;
import java.util.List;

class ColecaoNomes {
    private List<String> nomes = new ArrayList<>();

    void adicionar(String nome) {
        nomes.add(nome);
    }

    MeuIterator criarIterator() {
        return new IteratorNomes(nomes);
    }
}
