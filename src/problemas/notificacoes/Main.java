package problemas.notificacoes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var gerenciadorNotificacoes = new GerenciadorNotificacoes();
        Scanner sc = new Scanner(System.in);
        //Interação
        System.out.println("Qual forma de envio? (email, push ou sms)");
        String tipo = sc.nextLine();

        System.out.println("Escreva uma mensagem:");
        String mensagem = sc.nextLine();

        System.out.println("Escreva que vai receber a mensagem");
        String destino = sc.nextLine();
        //Resultados
        switch (tipo){
            case "email" -> gerenciadorNotificacoes.processarComunicacao(new ServicoEmail(), mensagem, destino);
            case "push" -> gerenciadorNotificacoes.processarComunicacao(new ServicoPush(), mensagem, destino);
            case "sms" -> gerenciadorNotificacoes.processarComunicacao(new ServicoSMS(), mensagem, destino);
            default -> System.out.println("Erro: tipo não indentificado");
        }
    }
}