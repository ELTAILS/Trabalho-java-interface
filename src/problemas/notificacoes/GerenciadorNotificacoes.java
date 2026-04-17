package problemas.notificacoes;

public class GerenciadorNotificacoes {
    public void processarComunicacao(Notificacoes notificacoes, String m, String d){
        notificacoes.servico(m,d);
    }
}