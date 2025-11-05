package org.example;

import org.dizitart.no2.Nitrite;
import org.dizitart.no2.objects.ObjectRepository;
import org.dizitart.no2.objects.filters.ObjectFilters;

public class Banco {
    private static Nitrite db;
    private static ObjectRepository<Cliente> clientesRepo;
    private static ObjectRepository<Locacao> locacoesRepo;
    private static ObjectRepository<Midia> midiasRepo;

    public static void iniciar() {
        if (db == null || db.isClosed()) {
            db = Nitrite.builder()
                    .filePath("banco_locadora.db")
                    .openOrCreate("admin", "admin");

            clientesRepo = db.getRepository(Cliente.class);
            locacoesRepo = db.getRepository(Locacao.class);
            midiasRepo = db.getRepository(Midia.class);
        }
    }

    public static ObjectRepository<Cliente> getClientesRepo() {
        return clientesRepo;
    }

    public static ObjectRepository<Locacao> getLocacoesRepo() {
        return locacoesRepo;
    }

    public static ObjectRepository<Midia> getMidiasRepo() {
        return midiasRepo;
    }

    public static void fechar() {
        if (db != null && !db.isClosed()) {
            db.close();
        }
    }

    public static void limparBanco() {
        if (clientesRepo != null) clientesRepo.remove(ObjectFilters.ALL);
        if (locacoesRepo != null) locacoesRepo.remove(ObjectFilters.ALL);
        if (midiasRepo != null) midiasRepo.remove(ObjectFilters.ALL);
    }
}