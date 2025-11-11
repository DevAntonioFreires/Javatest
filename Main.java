import java.util.ArrayList;
import java.util.Scanner;

interface Exibivel {
    void exibirInfo();
}

// Classe Produto
class Produto implements Exibivel {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Produto: " + nome + " | Preço: R$" + preco);
    }
}
// Classe Cliente
class Cliente implements Exibivel {
    private String nome;
    private String email;

    public Cliente(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Cliente: " + nome + " | Email: " + email);
    }
}

// Classe Pedido
class Pedido implements Exibivel {
    private Cliente cliente;
    private ArrayList<Produto> produtos;
    private boolean entregue;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
        this.entregue = false;
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void concluirEntrega() {
        entregue = true;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public boolean isEntregue() {
        return entregue;
    }

    @Override
    public void exibirInfo() {
        System.out.println("=== Pedido do Cliente: " + cliente.getNome() + " ===");
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto adicionado.");
        } else {
            for (Produto p : produtos) {
                p.exibirInfo();
            }
        }
        System.out.println("Status: " + (entregue ? "Entregue" : "Pendente"));
        System.out.println("==============================");
    }
}

// Classe Loja
class Loja {
    private String nome;
    public ArrayList<Produto> produtos;
    public ArrayList<Cliente> clientes;
    public ArrayList<Pedido> pedidos;

    public Loja(String nome) {
        this.nome = nome;
        this.produtos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    // Produto
    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public Produto buscarProduto(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }

    public void listarProdutos() {
        System.out.println("=== Produtos Disponíveis ===");
        for (Produto p : produtos) {
            p.exibirInfo();
        }
        System.out.println("============================\n");
    }

    // Cliente
    public void adicionarCliente(Cliente c) {
        clientes.add(c);
    }

    public Cliente buscarCliente(String nome) {
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    public void listarClientes() {
        System.out.println("=== Clientes Cadastrados ===");
        for (Cliente c : clientes) {
            c.exibirInfo();
        }
        System.out.println("============================\n");
    }

    // Pedido
    public void criarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void listarPedidos() {
        System.out.println("=== Lista de Pedidos ===");
        for (Pedido p : pedidos) {
            p.exibirInfo();
        }
        System.out.println("========================\n");
    }
}

// Classe Utils
class Utils {
    public static void exibirMenuPrincipal() {
        System.out.println("1. Adicionar Produto");
        System.out.println("2. Listar Produtos");
        System.out.println("3. Adicionar Cliente");
        System.out.println("4. Listar Clientes");
        System.out.println("5. Criar Pedido");
        System.out.println("6. Listar Pedidos");
        System.out.println("7. Concluir Pedido");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static boolean validarDouble(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

// Classe principal sem public
class SistemaCompleto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Loja loja = new Loja("MegaTech");
        int opcao = -1; // inicializando para evitar erro

        do {
            System.out.println("\n=== " + loja.getNome() + " ===");
            Utils.exibirMenuPrincipal();
            String input = scanner.nextLine();
            if (!input.matches("\\d+")) {
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }
            opcao = Integer.parseInt(input);

            switch (opcao) {
                case 1:
                    System.out.print("Nome do Produto: ");
                    String nomeProduto = scanner.nextLine();
                    System.out.print("Preço do Produto: ");
                    String precoStr = scanner.nextLine();
                    if (Utils.validarDouble(precoStr)) {
                        double preco = Double.parseDouble(precoStr);
                        loja.adicionarProduto(new Produto(nomeProduto, preco));
                        System.out.println("Produto adicionado!");
                    } else {
                        System.out.println("Preço inválido!");
                    }
                    break;
                case 2:
                    loja.listarProdutos();
                    break;
                case 3:
                    System.out.print("Nome do Cliente: ");
                    String nomeCliente = scanner.nextLine();
                    System.out.print("Email do Cliente: ");
                    String email = scanner.nextLine();
                    loja.adicionarCliente(new Cliente(nomeCliente, email));
                    System.out.println("Cliente adicionado!");
                    break;
                case 4:
                    loja.listarClientes();
                    break;
                case 5:
                    System.out.print("Nome do Cliente: ");
                    String cNome = scanner.nextLine();
                    Cliente cliente = loja.buscarCliente(cNome);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }
                    Pedido pedido = new Pedido(cliente);
                    while (true) {
                        System.out.print("Adicionar Produto ao Pedido (nome ou 'fim'): ");
                        String pNome = scanner.nextLine();
                        if (pNome.equalsIgnoreCase("fim")) break;
                        Produto prod = loja.buscarProduto(pNome);
                        if (prod != null) {
                            pedido.adicionarProduto(prod);
                            System.out.println("Produto adicionado ao pedido!");
                        } else {
                            System.out.println("Produto não encontrado!");
                        }
                    }
                    loja.criarPedido(pedido);
                    System.out.println("Pedido criado!");
                    break;
                case 6:
                    loja.listarPedidos();
                    break;
                case 7:
                    System.out.print("Nome do Cliente para concluir pedido: ");
                    String cliNome = scanner.nextLine();
                    boolean encontrado = false;
                    for (Pedido p : loja.pedidos) {
                        if (p.getCliente().getNome().equalsIgnoreCase(cliNome) && !p.isEntregue()) {
                            p.concluirEntrega();
                            System.out.println("Pedido concluído!");
                            encontrado = true;
                        }
                    }
                    if (!encontrado) System.out.println("Pedido não encontrado ou já concluído!");
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
