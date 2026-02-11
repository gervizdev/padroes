public abstract class AtendenteBase implements Atendente {
    protected Atendente proximo;

    @Override
    public void setProximo(Atendente proximo) {
        this.proximo = proximo;
    }

    protected void passarProximo(Solicitacao s) {
        if (proximo != null) proximo.processar(s);
    }
}
