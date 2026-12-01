import commands.Command;
import java.util.List;

public class ControleRemoto {

    public void executarComando(Command comando) {
        comando.execute();
        comando.store();
    }

    public void restaurarAposPane() {
        List<Command> historico = Command.load();
        System.out.println("[ControleRemoto] Recarregando " + historico.size() + " comandos do disco...");
        for (Command comando : historico) {
            comando.execute();
        }
    }
}
