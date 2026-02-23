public class Moto extends Veiculo implements InterafaceVeiculo {
    private int cilindradas;
    private boolean partidaEletrica;
    private String categoria;

    public Moto(String marca,String modelo, int ano, String cor,double preco,
        int velocidade,int cilindradas,boolean partidaEletrica,String categoria){
            super(marca, modelo, ano, cor, preco, velocidade);
            this.cilindradas = cilindradas;
            this.partidaEletrica = partidaEletrica;
            this.categoria = categoria;
        }

    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Moto pronta para pilotagem.");
    }

    @Override
    public void desligar(){
        super.desligar();
        System.out.println("Moto desligada.");
    }

    @Override
    public String resumo() {
        return super.resumo()
            + " | Cilindradas: " + cilindradas
            + " | Partida eletrica: " + (partidaEletrica ? "Sim" : "Nao")
            + " | Categoria: " + categoria;
    }
}
