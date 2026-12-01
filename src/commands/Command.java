package commands;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public interface Command extends Serializable {
    Path ARQUIVO_BACKUP = Path.of("historico_comandos.dat");

    void execute();

    default void store() {
        List<Command> historico = load();
        historico.add(this);
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(ARQUIVO_BACKUP))) {
            out.writeObject(historico);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao armazenar comando em disco: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    static List<Command> load() {
        if (!Files.exists(ARQUIVO_BACKUP)) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(ARQUIVO_BACKUP))) {
            return (List<Command>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erro ao carregar historico de comandos: " + e.getMessage(), e);
        }
    }

    static void limparHistorico() {
        try {
            Files.deleteIfExists(ARQUIVO_BACKUP);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao limpar historico: " + e.getMessage(), e);
        }
    }
}
