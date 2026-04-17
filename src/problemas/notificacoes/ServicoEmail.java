package problemas.notificacoes;

class ServicoEmail implements Notificacoes{
    @Override
    public void servico(String mensagem, String destino) {
        System.out.println("Conectando ao servidor SMTP...");
        System.out.println("Enviando Email para " + destino + ": " + mensagem);
    }
}
