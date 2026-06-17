public class Main {
    public static void main(String[] args) {
        System.out.println("Mediator");

        SalaChat sala = new SalaChat();
        Usuario joao = new Usuario("Joao", sala);
        Usuario maria = new Usuario("Maria", sala);
        Usuario pedro = new Usuario("Pedro", sala);

        sala.adicionar(joao);
        sala.adicionar(maria);
        sala.adicionar(pedro);

        joao.enviar("Oi pessoal");
        maria.enviar("Oi Joao");
    }
}
