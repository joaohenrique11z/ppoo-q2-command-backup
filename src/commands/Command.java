package commands;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public interface Command extends Serializable {
    String ARQUIVO_BACKUP = "historico_comandos.dat";

    void execute();

    default void store() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQUIVO_BACKUP, true))) {
            out.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao armazenar comando: " + e.getMessage(), e);
        }
    }

    static List<Command> load() {
        List<Command> comandos = new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARQUIVO_BACKUP))) {
            while (true) {
                comandos.add((Command) in.readObject());
            }
        } catch (IOException | ClassNotFoundException e) {
            // fim da leitura
        }
        return comandos;
    }
}
