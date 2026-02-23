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
                        listarVeiculosDisponiveis();
                        break;
                    case 3:
                        realizarVenda(scanner);
                        break;
                    case 4:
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
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n===== MENU CONCESSIONARIA =====");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Ver veiculos disponiveis");
        System.out.println("3 - Realizar venda");
        System.out.println("4 - Relatorio");
        System.out.println("0 - Sair");
    }

    public void cadastrarCliente(Scanner scanner) {
        try {
            System.out.println("\n--- Cadastro de Cliente ---");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();

            Pessoa cliente = new Pessoa(nome, cpf, telefone, email);
            clientes.add(cliente);

            System.out.println("Cliente cadastrado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }

    public void listarVeiculosDisponiveis() {
        System.out.println("\n--- Veiculos Disponiveis ---");

        if (veiculosDisponiveis.isEmpty()) {
            System.out.println("Nenhum veiculo disponivel no momento.");
            return;
        }

        for (int i = 0; i < veiculosDisponiveis.size(); i++) {
            Veiculo v = veiculosDisponiveis.get(i);
            System.out.println(
                (i + 1) + " - " +
                v.getMarca() + " " + v.getModelo() +
                " | Ano: " + v.getAno() +
                " | Cor: " + v.getCor() +
                " | Preco: R$ " + v.getPreco()
            );
        }
    }

    public void realizarVenda(Scanner scanner) {
        try {
            System.out.println("\n--- Realizar Venda ---");

            if (clientes.isEmpty()) {
                System.out.println("Nao ha clientes cadastrados. Cadastre um cliente antes da venda.");
                return;
            }

            if (veiculosDisponiveis.isEmpty()) {
                System.out.println("Nao ha veiculos disponiveis para venda.");
                return;
            }

            System.out.print("CPF do cliente: ");
            String cpf = scanner.nextLine();
            Pessoa cliente = buscarClientePorCpf(cpf);

            if (cliente == null) {
                System.out.println("Cliente nao encontrado.");
                return;
            }

            listarVeiculosDisponiveis();
            int indiceVeiculo = lerInteiro(scanner, "Selecione o numero do veiculo: ") - 1;

            if (indiceVeiculo < 0 || indiceVeiculo >= veiculosDisponiveis.size()) {
                System.out.println("Veiculo invalido.");
                return;
            }

            Veiculo veiculo = veiculosDisponiveis.get(indiceVeiculo);

            System.out.print("Forma de pagamento: ");
            String formaPagamento = scanner.nextLine();

            System.out.print("Nome do vendedor: ");
            String vendedor = scanner.nextLine();

            Venda venda = new Venda(
                proximoIdVenda,
                cliente,
                veiculo,
                veiculo.getPreco(),
                formaPagamento,
                vendedor
            );

            venda.concluirVenda();
            vendas.add(venda);
            veiculosDisponiveis.remove(indiceVeiculo);
            proximoIdVenda++;

            System.out.println("Venda realizada com sucesso.");
            venda.exibirResumoVenda();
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
            for (Venda venda : vendas) {
                totalVendido += venda.getValorVenda();
            }
            System.out.println("Total vendido: R$ " + totalVendido);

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

    private Pessoa buscarClientePorCpf(String cpf) {
        for (Pessoa cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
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
}
