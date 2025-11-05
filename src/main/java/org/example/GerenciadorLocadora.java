package org.example;

import org.dizitart.no2.objects.ObjectRepository;
import org.dizitart.no2.objects.filters.ObjectFilters;

import java.util.List;

public class GerenciadorLocadora {
    private final ObjectRepository<Cliente> clientesRepo;
    private final ObjectRepository<Midia> midiasRepo;
    private final ObjectRepository<Locacao> locacoesRepo;

    public GerenciadorLocadora() {
        Banco.iniciar();
        clientesRepo = Banco.getClientesRepo();
        midiasRepo = Banco.getMidiasRepo();
        locacoesRepo = Banco.getLocacoesRepo();
    }

    // ================= CADASTROS =================

    public void cadClientes(Cliente cliente) {
        clientesRepo.insert(cliente);
    }

    public void cadMidias(Midia midia) {
        midiasRepo.insert(midia);
    }

    public void cadLocacoes(Locacao locacao) {
        locacoesRepo.insert(locacao);
    }

    // ================= LISTAGENS =================

    public boolean listarClientes() {
        List<Cliente> clientes = clientesRepo.find().toList();
        if (clientes.isEmpty()) {
            return true;
        } else {
            for (int i = 0; i < clientes.size(); i++) {
                Cliente c = clientes.get(i);
                System.out.println("[" + i + "] - Nome: " + c.getNome() + ", Email: " + c.getEmail() + ", CPF: " + c.getCpf());
            }
            return false;
        }
    }

    public boolean listarMidias() {
        List<Midia> midias = midiasRepo.find().toList();
        if (midias.isEmpty()) {
            return true;
        } else {
            for (int i = 0; i < midias.size(); i++) {
                System.out.println("[" + i + "] - " + midias.get(i).exibirInfo());
            }
            return false;
        }
    }

    public boolean listarLocacoes() {
        List<Locacao> locacoes = locacoesRepo.find().toList();
        if (locacoes.isEmpty()) {
            return true;
        } else {
            for (int i = 0; i < locacoes.size(); i++) {
                Locacao l = locacoes.get(i);
                System.out.println("[" + i + "] - Cliente: " + l.getCliente().getNome()
                        + ", Obra alocada: " + l.getMidia().getTituloObra()
                        + ", Dias: " + l.getDias()
                        + ", Valor total: " + l.getValorTotal()
                        + ", Ativa: " + (l.getAtiva() ? "Sim" : "Não"));
            }
            return false;
        }
    }

    public boolean listarMidiasDisponiveis() {
        List<Midia> midias = midiasRepo.find().toList();
        if (midias.isEmpty()) {
            return true;
        } else {
            boolean vazio = true;
            for (int i = 0; i < midias.size(); i++) {
                if (!midias.get(i).getAlocado()) {
                    System.out.println("[" + i + "] - " + midias.get(i).exibirInfo());
                    vazio = false;
                }
            }
            return vazio;
        }
    }

    // ================= OPERAÇÕES =================

    public void alocar(Cliente cliente, Midia midia, int dias) {
        midia.setAlocado(true);
        midiasRepo.update(midia);
        Locacao locacao = new Locacao(cliente, midia, dias);
        locacoesRepo.insert(locacao);
    }

    public boolean devolucao(Locacao locacao) {
        List<Locacao> locacoes = locacoesRepo.find().toList();
        if (locacoes.isEmpty()) {
            return true;
        } else {
            for (Locacao l : locacoes) {
                if (l.equals(locacao)) {
                    if (l.getMidia().getTipo().equalsIgnoreCase("VHS")) {
                        int opc = Teclado.readInt("Cliente rebobinou a fita ao devolver:\n[1] - Sim\n[2] - Não\n");
                        Vhs vhs = (Vhs) l.getMidia();
                        vhs.setRebobinada(opc == 1);
                        midiasRepo.update(vhs);
                        l.setValorTotal(l.getMidia().calcularPreco(l.getDias()));
                    }
                    l.finalizarLocacao();
                    locacoesRepo.update(l);
                    System.out.println("Preço final: R$" + l.getValorTotal());
                }
            }
            return false;
        }
    }

    public boolean valorTotal() {
        List<Locacao> locacoes = locacoesRepo.find().toList();
        if (locacoes.isEmpty()) {
            return true;
        } else {
            double total = 0;
            for (Locacao l : locacoes) {
                total += l.getValorTotal();
            }
            System.out.println("Valor total: " + total);
            return false;
        }
    }

    // ================= ENCERRAMENTO =================

    public void fecharBanco() {
        Banco.fechar();
    }
}