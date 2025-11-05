package org.example;

public class Main {
    public static void main(String[] args) {

        GerenciadorLocadora g = new GerenciadorLocadora();
        int opc;
        do {
            System.out.println("\n=== LOCADORA ===");
            System.out.println("[1] - Cadastrar cliente");
            System.out.println("[2] - Cadastrar mídia");
            System.out.println("[3] - Cadastrar locação");
            System.out.println("[4] - Devolução");
            System.out.println("[5] - Listar clientes");
            System.out.println("[6] - Listar mídias");
            System.out.println("[7] - Listar locações");
            System.out.println("[8] - Valor total locações");
            System.out.println("[9] - Sair");
            opc = Teclado.readInt("Opção: ");

            switch (opc) {
                case 1 -> { // Cadastrar cliente
                    String nome = Teclado.readString("Nome: ");
                    String email = Teclado.readString("E-mail: ");
                    String cpf = Teclado.readString("CPF: ");
                    Cliente c = new Cliente(nome, email, cpf);
                    g.cadClientes(c);
                    System.out.println("Cliente cadastrado com sucesso!");
                }

                case 2 -> { // Cadastrar mídia
                    System.out.println("\n[1] - VHS");
                    System.out.println("[2] - DVD");
                    int tipo = Teclado.readInt("Tipo de mídia: ");
                    String titulo = Teclado.readString("Título da obra: ");
                    double preco = Teclado.readDouble("Preço base: ");

                    Midia m = null;
                    if (tipo == 1) {
                        m = new Vhs(titulo, preco, false);
                    } else if (tipo == 2) {
                        m = new Dvd(titulo, preco, false);
                    } else {
                        System.out.println("Tipo inválido!");
                    }

                    if (m != null) {
                        g.cadMidias(m);
                        System.out.println("Mídia cadastrada com sucesso!");
                    }
                }

                case 3 -> { // Cadastrar locação
                    if (g.listarClientes()) {
                        System.out.println("Nenhum cliente cadastrado.");
                        break;
                    }

                    int clienteIndex = Teclado.readInt("Escolha o cliente pelo índice: ");
                    Cliente cliente = Banco.getClientesRepo().find().toList().get(clienteIndex);

                    if (g.listarMidiasDisponiveis()) {
                        System.out.println("Nenhuma mídia disponível.");
                        break;
                    }

                    int midiaIndex = Teclado.readInt("Escolha a mídia pelo índice: ");
                    Midia midia = Banco.getMidiasRepo().find().toList().get(midiaIndex);

                    int dias = Teclado.readInt("Quantidade de dias: ");

                    g.alocar(cliente, midia, dias);
                    System.out.println("Locação registrada com sucesso!");
                }

                case 4 -> { // Devolução
                    if (g.listarLocacoes()) {
                        System.out.println("Nenhuma locação encontrada.");
                        break;
                    }

                    int locIndex = Teclado.readInt("Escolha a locação pelo índice: ");
                    Locacao loc = Banco.getLocacoesRepo().find().toList().get(locIndex);
                    g.devolucao(loc);
                }

                case 5 -> { // Listar clientes
                    if (g.listarClientes()) System.out.println("Nenhum cliente cadastrado.");
                }

                case 6 -> { // Listar mídias
                    if (g.listarMidias()) System.out.println("Nenhuma mídia cadastrada.");
                }

                case 7 -> { // Listar locações
                    if (g.listarLocacoes()) System.out.println("Nenhuma locação cadastrada.");
                }

                case 8 -> { // Valor total das locações
                    if (g.valorTotal()) System.out.println("Nenhuma locação cadastrada.");
                }

                case 9 -> { // Sair
                    g.fecharBanco();
                    System.out.println("Encerrando o sistema...");
                }

                default -> System.out.println("Opção inválida!");
            }

        } while (opc != 9);
    }
}