import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Concessionaria {
    private final List<Veiculo> veiculosDisponiveis;
    private final List<Pessoa> clientes;
    private final List<Venda> vendas;
    private int proximoIdVenda;

    public Concessionaria() {
        this.veiculosDisponiveis = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.proximoIdVenda = 1;
        carregarEstoqueInicial();
    }

    private void carregarEstoqueInicial() {
        veiculosDisponiveis.add(new Veiculo("BMW", "320i", 2022, "Preto", 300000.0, 0));
        veiculosDisponiveis.add(new Carro("Toyota", "Corolla", 2021, "Branco", 140000.0, 0, 4, "Flex", 470));
        veiculosDisponiveis.add(new Moto("BMW", "GS 1000", 2012, "Preto", 65000.0, 0, 1000, true, "Trail"));
        veiculosDisponiveis.add(new Caminhonete("Ford", "Ranger", 2023, "Cinza", 235000.0, 0, 1100, true));
    }

    public void iniciarMenu() {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            try {
                exibirMenu();
                opcao = lerInteiro(scanner, "Escolha uma opcao: ");

                switch (opcao) {
                    case 1:
                        cadastrarCliente(scanner);
                        break;
                    case 2:
                        exibirClientesCadastrados();
                        break;
                    case 3:
                        listarVeiculosDisponiveis();
                        break;
                    case 4:
                        sugerirVeiculoPorBiotipo(scanner);
                        break;
                    case 5:
                        realizarVenda(scanner);
                        break;
                    case 6:
                        exibirRelatorio();
                        break;
                    case 0:
                        System.out.println("Encerrando sistema da concessionaria...");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (Exception e) {
                System.out.println("Erro no menu: " + e.getMessage());
                opcao = -1;
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n===== MENU CONCESSIONARIA =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Ver clientes cadastrados");
        System.out.println("3 - Ver veiculos disponiveis");
        System.out.println("4 - Sugerir veiculo por biotipo");
        System.out.println("5 - Realizar venda");
        System.out.println("6 - Relatorio");
        System.out.println("0 - Sair");
    }

    public void cadastrarCliente(Scanner scanner) {
        try {
            System.out.println("\n--- Cadastro de Cliente ---");
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine().trim();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine().trim();
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            System.out.print("Biotipo (alto, baixo, familia, aventureiro, urbano): ");
            String biotipo = scanner.nextLine().trim();

            validarCadastroCliente(nome, cpf, email);

            Pessoa cliente = new Pessoa(nome, cpf, telefone, email, biotipo);
            clientes.add(cliente);

            System.out.println("Cliente cadastrado com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de validacao: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    public void exibirClientesCadastrados() {
        System.out.println("\n--- Clientes Cadastrados ---");
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + " - " + clientes.get(i));
        }
    }

    public void listarVeiculosDisponiveis() {
        mostrarVeiculos(veiculosDisponiveis, "Veiculos Disponiveis");
    }

    private void mostrarVeiculos(List<Veiculo> lista, String titulo) {
        System.out.println("\n--- " + titulo + " ---");

        if (lista.isEmpty()) {
            System.out.println("Nenhum veiculo disponivel no momento.");
            return;
        }

        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + " - " + lista.get(i).resumo());
        }
    }

    public void sugerirVeiculoPorBiotipo(Scanner scanner) {
        try {
            if (clientes.isEmpty()) {
                System.out.println("Cadastre um cliente antes de solicitar sugestao.");
                return;
            }

            if (veiculosDisponiveis.isEmpty()) {
                System.out.println("Nao ha veiculos disponiveis para sugerir.");
                return;
            }

            System.out.print("CPF do cliente para sugestao: ");
            String cpf = scanner.nextLine().trim();
            Pessoa cliente = buscarClientePorCpf(cpf);

            Veiculo sugestao = escolherSugestao(cliente.getBiotipo());
            System.out.println("Sugestao para " + cliente.getNome() + " (biotipo: " + cliente.getBiotipo() + "): ");
            System.out.println(sugestao.resumo());
        } catch (ClienteNaoEncontradoException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (VeiculoIndisponivelException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao sugerir veiculo: " + e.getMessage());
        }
    }

    private Veiculo escolherSugestao(String biotipo) throws VeiculoIndisponivelException {
        if (veiculosDisponiveis.isEmpty()) {
            throw new VeiculoIndisponivelException("Nao existe veiculo no estoque para sugerir.");
        }

        String chave = biotipo == null ? "" : biotipo.toLowerCase();

        if (chave.contains("aventureiro")) {
            Veiculo v = buscarPrimeiroPorClasse(Moto.class);
            if (v != null) return v;
            v = buscarPrimeiroPorClasse(Caminhonete.class);
            if (v != null) return v;
        }

        if (chave.contains("alto")) {
            Veiculo v = buscarPrimeiroPorClasse(Caminhonete.class);
            if (v != null) return v;
            v = buscarPrimeiroPorClasse(Carro.class);
            if (v != null) return v;
        }

        if (chave.contains("familia")) {
            Veiculo v = buscarPrimeiroPorClasse(Carro.class);
            if (v != null) return v;
            v = buscarPrimeiroPorClasse(Caminhonete.class);
            if (v != null) return v;
        }

        if (chave.contains("baixo") || chave.contains("urbano")) {
            Veiculo v = buscarMaisBarato();
            if (v != null) return v;
        }

        Veiculo fallback = buscarMaisBarato();
        if (fallback == null) {
            throw new VeiculoIndisponivelException("Nao foi possivel selecionar sugestao de veiculo.");
        }
        return fallback;
    }

    private Veiculo buscarPrimeiroPorClasse(Class<?> tipo) {
        for (Veiculo veiculo : veiculosDisponiveis) {
            if (tipo.isInstance(veiculo)) {
                return veiculo;
            }
        }
        return null;
    }

    private Veiculo buscarMaisBarato() {
        if (veiculosDisponiveis.isEmpty()) {
            return null;
        }

        Veiculo escolhido = veiculosDisponiveis.get(0);
        for (Veiculo veiculo : veiculosDisponiveis) {
            if (veiculo.getPreco() < escolhido.getPreco()) {
                escolhido = veiculo;
            }
        }
        return escolhido;
    }

    public void realizarVenda(Scanner scanner) {
        try {
            System.out.println("\n--- Realizar Venda ---");

            if (clientes.isEmpty()) {
                System.out.println("Nao ha clientes cadastrados. Cadastre um cliente antes da venda.");
                return;
            }

            if (veiculosDisponiveis.isEmpty()) {
                throw new VeiculoIndisponivelException("Nao ha veiculos disponiveis para venda.");
            }

            System.out.print("CPF do cliente: ");
            String cpf = scanner.nextLine().trim();
            Pessoa cliente = buscarClientePorCpf(cpf);

            listarVeiculosDisponiveis();
            int indiceVeiculo = lerInteiro(scanner, "Selecione o numero do veiculo: ") - 1;
            Veiculo veiculo = buscarVeiculoPorIndice(indiceVeiculo);

            double valorSugerido = veiculo.getPreco();
            System.out.println("Preco de tabela: R$ " + formatarMoeda(valorSugerido));
            double valorVenda = lerDouble(scanner, "Digite o valor final da venda: R$ ");

            System.out.print("Forma de pagamento: ");
            String formaPagamento = scanner.nextLine().trim();

            System.out.print("Nome do vendedor: ");
            String vendedor = scanner.nextLine().trim();

            Venda venda = new Venda(
                proximoIdVenda,
                cliente,
                veiculo,
                valorVenda,
                formaPagamento,
                vendedor
            );

            venda.concluirVenda();
            vendas.add(venda);
            veiculosDisponiveis.remove(indiceVeiculo);
            proximoIdVenda++;

            System.out.println("Venda realizada com sucesso.");
            venda.exibirResumoVenda();
        } catch (ClienteNaoEncontradoException | VeiculoIndisponivelException e) {
            System.out.println("Erro da transacao: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro ao realizar venda: " + e.getMessage());
        }
    }

    public void exibirRelatorio() {
        try {
            System.out.println("\n===== RELATORIO DA CONCESSIONARIA =====");
            System.out.println("Clientes cadastrados: " + clientes.size());
            System.out.println("Veiculos disponiveis: " + veiculosDisponiveis.size());
            System.out.println("Vendas realizadas: " + vendas.size());

            double totalVendido = 0.0;
            double totalCustos = 0.0;
            double resultado = 0.0;

            for (Venda venda : vendas) {
                totalVendido += venda.getValorVenda();
                totalCustos += venda.getCustoVeiculo();
                resultado += venda.calcularResultadoFinanceiro();
            }

            System.out.println("Total vendido: R$ " + formatarMoeda(totalVendido));
            System.out.println("Total de custos: R$ " + formatarMoeda(totalCustos));
            if (resultado >= 0) {
                System.out.println("Resultado geral: LUCRO de R$ " + formatarMoeda(resultado));
            } else {
                System.out.println("Resultado geral: PERDA de R$ " + formatarMoeda(Math.abs(resultado)));
            }

            if (vendas.isEmpty()) {
                System.out.println("Nenhuma venda registrada.");
                return;
            }

            System.out.println("\n--- Detalhes das Vendas ---");
            for (Venda venda : vendas) {
                venda.exibirResumoVenda();
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Erro ao gerar relatorio: " + e.getMessage());
        }
    }

    private Pessoa buscarClientePorCpf(String cpf) throws ClienteNaoEncontradoException {
        for (Pessoa cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        throw new ClienteNaoEncontradoException("Cliente nao encontrado para CPF: " + cpf);
    }

    private Veiculo buscarVeiculoPorIndice(int indice) throws VeiculoIndisponivelException {
        if (indice < 0 || indice >= veiculosDisponiveis.size()) {
            throw new VeiculoIndisponivelException("Indice de veiculo invalido.");
        }
        return veiculosDisponiveis.get(indice);
    }

    private void validarCadastroCliente(String nome, String cpf, String email) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatorio.");
        }
        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF obrigatorio.");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email obrigatorio.");
        }

        for (Pessoa cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                throw new IllegalArgumentException("CPF ja cadastrado.");
            }
        }
    }

    private int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private double lerDouble(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().replace(",", ".");
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor monetario valido.");
            }
        }
    }

    private String formatarMoeda(double valor) {
        return String.format("%.2f", valor);
    }
}
