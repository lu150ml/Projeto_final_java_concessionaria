import java.time.LocalDateTime;

public class Venda {
    private int id;
    private Pessoa cliente;
    private Veiculo veiculoVendido;
    private LocalDateTime dataHora;
    private double valorVenda;
    private String formaPagamento;
    private String status;
    private String vendedor;

    public Venda(int id, Pessoa cliente, Veiculo veiculoVendido, double valorVenda, String formaPagamento, String vendedor) {
        this.id = id;
        this.cliente = cliente;
        this.veiculoVendido = veiculoVendido;
        this.dataHora = LocalDateTime.now();
        this.valorVenda = valorVenda;
        this.formaPagamento = formaPagamento;
        this.status = "ABERTA";
        this.vendedor = vendedor;
    }

    public int getId() {
        return id;
    }

    public Pessoa getCliente() {
        return cliente;
    }

    public Veiculo getVeiculoVendido() {
        return veiculoVendido;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public String getStatus() {
        return status;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void concluirVenda() {
        this.status = "CONCLUIDA";
    }

    public void cancelarVenda() {
        this.status = "CANCELADA";
    }

    public void exibirResumoVenda() {
        System.out.println("===== RESUMO DA VENDA =====");
        System.out.println("ID: " + id);
        System.out.println("Data/Hora: " + dataHora);
        System.out.println(cliente);
        System.out.println("Veiculo: " + veiculoVendido.getMarca() + " " + veiculoVendido.getModelo() + " (" + veiculoVendido.getAno() + ")");
        System.out.println("Valor: R$ " + valorVenda);
        System.out.println("Pagamento: " + formaPagamento);
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Status: " + status);
    }
}
