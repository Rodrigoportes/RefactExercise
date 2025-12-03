package br.com.infnet.Exercise2;

import br.com.infnet.InvoiceType;

public class Invoice {
    private String clientName;
    private String clientEmail;
    private double amount;
    private InvoiceType type;

    public void process() {

        if (clientEmail == null || !clientEmail.contains("@")) {
            System.out.println("Email inválido. Falha no envio.");
            return;
        }

        System.out.println(type.getDescricao());
        System.out.println("--- NOTA FISCAL ---");
        System.out.println("Cliente: " + clientName);
        System.out.println("Valor: " + amount);
        System.out.println("Tipo: " + type.getDescricao());

        String nota =
                "=== NOTA FISCAL ===\n" +
                        "Cliente: " + clientName + "\n" +
                        "Valor: " + amount + "\n" +
                        "Tipo: " + type.getDescricao() + "\n";

        enviarPorEmail(clientEmail, nota);
    }

    private void enviarPorEmail(String email, String conteudo) {
        System.out.println("Enviando email para: " + email);
        System.out.println("Conteúdo:\n" + conteudo);
    }
}
