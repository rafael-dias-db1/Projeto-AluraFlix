package br.com.excecao;

public class ErroDeConversaoAnoException extends RuntimeException {
    private String mensagem;

    public ErroDeConversaoAnoException(String msg) {
        this.mensagem = msg;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
