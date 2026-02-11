public class StripeAdapter implements Pagamento {
    private StripeAPI stripeAPI;

    public StripeAdapter(StripeAPI stripeAPI) {
        this.stripeAPI = stripeAPI;
    }

    @Override
    public void processarPagamento(double valor) {
        stripeAPI.pagarStripe(valor);
    }
}
