package problemas.notificacoes;

class ServicoSMS implements Notificacoes{
    @Override
    public void servico(String mensagem, String destino) {
        System.out.println("Conectando ao Gateway de Telefonia...");
        System.out.println("Enviando SMS para " + destino + ": " + mensagem);
    }
}
