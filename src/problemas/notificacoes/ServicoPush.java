package problemas.notificacoes;

class ServicoPush implements Notificacoes{
    @Override
    public void servico(String mensagem, String destino) {
        System.out.println("Conectando ao Firebase/Apple Push...");
        System.out.println("Enviando Push para " + destino + ": " + mensagem);
    }
}
