public class main {
    public static void main(String[] args) {
        Pessoa cliente = new Pessoa("Joao Silva", "123.456.789-00", "(11) 99999-0000", "joao@email.com");

        Veiculo veiculo = new Veiculo("bmw", "320i", 2022, "preto", 300.000, 230);
        Moto moto = new Moto("BMW", "GS 1000", 2012, "Preto", 65000.0, 0, 1000, true, "Trail");

        System.out.println(cliente);
        moto.exibirInfo();
        veiculo.exibirInfo();
    }
}
