public class Carro extends Veiculo {
    private int nPortas;
    private String tipoDeCombustivel;
    private int capacidadePortaMala;

    public Carro(String marca,String modelo, int ano, String cor,double preco,int velocidade,
        int nPortas,String tipoDeCombustivel,int capacidadePortaMala){
        super(marca, modelo, ano, cor, preco, velocidade);
        this.nPortas = nPortas;
        this.tipoDeCombustivel = tipoDeCombustivel;
        this.capacidadePortaMala = capacidadePortaMala;
    }

    @Override
    public String resumo() {
        return super.resumo()
            + " | Portas: " + nPortas
            + " | Combustivel: " + tipoDeCombustivel
            + " | Porta-mala: " + capacidadePortaMala + "L";
    }
}
