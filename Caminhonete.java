public class Caminhonete extends Veiculo {
    private int capacidadeCargaKg;
    private boolean tracao4x4;

    public Caminhonete(String marca, String modelo, int ano, String cor, double preco, int velocidade,
                       int capacidadeCargaKg, boolean tracao4x4) {
        super(marca, modelo, ano, cor, preco, velocidade);
        this.capacidadeCargaKg = capacidadeCargaKg;
        this.tracao4x4 = tracao4x4;
    }

    @Override
    public String resumo() {
        return super.resumo()
            + " | Carga: " + capacidadeCargaKg + "kg"
            + " | Tracao 4x4: " + (tracao4x4 ? "Sim" : "Nao");
    }
}
