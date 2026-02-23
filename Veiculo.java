public class Veiculo implements InterafaceVeiculo {
private String marca;
private String modelo;
private int ano;
private String cor;
private double preco;
private int velocidade;
private boolean ligado;

Veiculo(String marca,String modelo, int ano, String cor,double preco,int velocidade){
    this.marca = marca;
    this.modelo = modelo;
    this.ano = ano;
    this.cor = cor;
    this.preco = preco;
    this.velocidade = velocidade;
    this.ligado = false;
}

@Override
public void acelerar(int velocidade) {
    if (ligado && velocidade > 0) {
        this.velocidade += velocidade;
        System.out.println("velocidade Atual:" +this.velocidade);
    }
}

@Override
public void desligar() {
   System.out.println("Carro desligado ...");
}

@Override
public void exibirInfo() {
    System.out.println("Marca: " + marca);
    System.out.println("Modelo: " + modelo);
    System.out.println("Ano: " + ano);
    System.out.println("Cor: " + cor);
    System.out.println("Preco: " + preco);
    System.out.println("Velocidade: " + velocidade);
    System.out.println("Ligado: " + ligado);
}

@Override
public void ligar() {
   System.out.println("carro ligado");
}

@Override
public void frear(int velocidade) {
    if (velocidade <= 0) {
        return;
    }
    this.velocidade -= velocidade;
    if (this.velocidade < 0) {
        this.velocidade = 0;
    }
}
}
