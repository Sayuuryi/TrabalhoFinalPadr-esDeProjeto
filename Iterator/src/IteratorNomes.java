import java.util.List;

class IteratorNomes implements MeuIterator {
    private List<String> nomes;
    private int posicao;

    IteratorNomes(List<String> nomes) {
        this.nomes = nomes;
    }

    public boolean temProximo() {
        return posicao < nomes.size();
    }

    public String proximo() {
        String nome = nomes.get(posicao);
        posicao++;
        return nome;
    }
}
