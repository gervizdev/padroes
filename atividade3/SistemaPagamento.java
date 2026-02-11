public class SistemaPagamento {
    public static void main(String[] args) {
        Pagamento pagamentoInterno = new PagamentoInterno();
        Pagamento pagamentoPayPal = new PayPalAdapter(new PayPalAPI());
        Pagamento pagamentoStripe = new StripeAdapter(new StripeAPI());

        System.out.println("Processando pagamento interno:");
        pagamentoInterno.processarPagamento(100.0);

        System.out.println("\nProcessando pagamento via PayPal:");
        pagamentoPayPal.processarPagamento(200.0);

        System.out.println("\nProcessando pagamento via Stripe:");
        pagamentoStripe.processarPagamento(300.0);
    }
}
