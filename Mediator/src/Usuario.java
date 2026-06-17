class Usuario {
    private String nome;
    private Chat sala;

    Usuario(String nome, Chat sala) {
        this.nome = nome;
        this.sala = sala;
    }

    String getNome() {
        return nome;
    }

    void enviar(String mensagem) {
        sala.enviar(mensagem, this);
    }

    void receber(String mensagem) {
        System.out.println(nome + " recebeu " + mensagem);
    }
}
