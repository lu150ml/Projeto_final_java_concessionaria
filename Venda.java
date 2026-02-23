import java.time.LocalDateTime;

public class Venda {
    private int id;
    private Pessoa cliente;
    private Veiculo veiculoVendido;
    private LocalDateTime dataHora;
    private double valorVenda;
    private double custoVeiculo;
    private String formaPagamento;
    private String status;
    private String vendedor;

    public Venda(int id, Pessoa cliente, Veiculo veiculoVendido, double valorVenda, String formaPagamento, String vendedor) {
        this.id = id;
        this.cliente = cliente;
        this.veiculoVendido = veiculoVendido;
        this.dataHora = LocalDateTime.now();
        this.valorVenda = valorVenda;
        this.custoVeiculo = veiculoVendido.getCustoAquisicao();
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

    public double getCustoVeiculo() {
        return custoVeiculo;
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

    public double calcularResultadoFinanceiro() {
        return valorVenda - custoVeiculo;
    }

    public String classificarResultado() {
        double resultado = calcularResultadoFinanceiro();
        if (resultado > 0) {
            return "LUCRO";
        }
        if (resultado < 0) {
            return "PERDA";
        }
        return "EMPATE";
    }

    public void exibirResumoVenda() {
        System.out.println("===== RESUMO DA VENDA =====");
        System.out.println("ID: " + id);
        System.out.println("Data/Hora: " + dataHora);
        System.out.println(cliente);
        System.out.println("Veiculo: " + veiculoVendido.getMarca() + " " + veiculoVendido.getModelo() + " (" + veiculoVendido.getAno() + ")");
        System.out.println("Valor de venda: R$ " + String.format("%.2f", valorVenda));
        System.out.println("Custo do veiculo: R$ " + String.format("%.2f", custoVeiculo));
        System.out.println("Resultado: " + classificarResultado() + " de R$ " + String.format("%.2f", Math.abs(calcularResultadoFinanceiro())));
        System.out.println("Pagamento: " + formaPagamento);
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Status: " + status);
    }
}
