public class LeiteDecorator extends BebidaDecorator {
    public LeiteDecorator(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + ", com leite";
    }

    @Override
    public double getPreco() {
        return bebida.getPreco() + 1.0;
    }
}
