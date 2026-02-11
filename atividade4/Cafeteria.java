public class Cafeteria {
    public static void main(String[] args) {
        Bebida cafeSimples = new Cafe();
        Bebida cafeComLeite = new LeiteDecorator(new Cafe());
        Bebida chaAdoçado = new AdoceDecorator(new Cha());
        Bebida chocolatePersonalizado = new SaborDecorator(new LeiteDecorator(new ChocolateQuente()), "baunilha");

        System.out.println("Bebida: " + cafeSimples.getDescricao() + " | Preço: R$ " + cafeSimples.getPreco());
        System.out.println("Bebida: " + cafeComLeite.getDescricao() + " | Preço: R$ " + cafeComLeite.getPreco());
        System.out.println("Bebida: " + chaAdoçado.getDescricao() + " | Preço: R$ " + chaAdoçado.getPreco());
        System.out.println("Bebida: " + chocolatePersonalizado.getDescricao() + " | Preço: R$ " + chocolatePersonalizado.getPreco());
    }
}
