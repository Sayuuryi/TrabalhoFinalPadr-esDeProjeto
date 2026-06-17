import java.util.ArrayList;
import java.util.List;

class SalaChat implements Chat {
    private List<Usuario> usuarios = new ArrayList<>();

    void adicionar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void enviar(String mensagem, Usuario usuario) {
        for (Usuario atual : usuarios) {
            if (atual != usuario) {
                atual.receber(usuario.getNome() + ": " + mensagem);
            }
        }
    }
}
