public class Main {
    public static void main(String[] args) {
        System.out.println("Iterator");

        ColecaoNomes nomes = new ColecaoNomes();
        nomes.adicionar("Ana");
        nomes.adicionar("Bruno");
        nomes.adicionar("Carla");

        MeuIterator iterator = nomes.criarIterator();

        while (iterator.temProximo()) {
            System.out.println("Nome: " + iterator.proximo());
        }
    }
}
