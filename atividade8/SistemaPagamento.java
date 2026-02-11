public class SistemaPagamento {
    public static void main(String[] args) {
        System.out.println("Processando pagamento com cartão de crédito:");
        Pagamento cartao = new PagamentoCartaoCredito();
        cartao.realizarPagamento();

        System.out.println("\nProcessando pagamento via PayPal:");
        Pagamento paypal = new PagamentoPaypal();
        paypal.realizarPagamento();
    }
}
