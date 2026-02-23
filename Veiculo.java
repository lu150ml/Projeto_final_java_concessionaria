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
public int getAno() {
    return ano;
}
public String getCor() {
    return cor;
}
public String getMarca() {
    return marca;
}
public String getModelo() {
    return modelo;
}
public double getPreco() {
    return preco;
}
public int getVelocidade() {
    return velocidade;
}

public void setAno(int ano) {
    this.ano = ano;
}
public void setCor(String cor) {
    this.cor = cor;
}
public void setLigado(boolean ligado) {
    this.ligado = ligado;
}
public void setMarca(String marca) {
    this.marca = marca;
}
public void setModelo(String modelo) {
    this.modelo = modelo;
}
public void setPreco(double preco) {
    this.preco = preco;
}
public void setVelocidade(int velocidade) {
    this.velocidade = velocidade;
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
