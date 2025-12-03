package br.com.infnet.Exercise1;

public class ClassificadorDeValores {

    private static final int LIMITE_ALTO = 10;
    private static final int CODIGO_CASO_RARO = -9999;

    private String classificar(int valor) {

        if (valor == CODIGO_CASO_RARO) {
            return "CASO RARO";
        }

        if (valor > LIMITE_ALTO) {
            return "ALTO";
        }

        if (valor == LIMITE_ALTO) {
            return "MÉDIO";
        }

        return "BAIXO";
    }

    public void imprimirClassificacao(int valor) {
        String classificacao = classificar(valor);
        System.out.println(classificacao);
    }

    public String obterClassificacao(int valor) {
        return classificar(valor);
    }
}

