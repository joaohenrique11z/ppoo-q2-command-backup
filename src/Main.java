import commands.*;
import devices.*;

public class Main {
    public static void main(String[] args) {
        // Limpa historico anterior para demonstracao limpa
        Command.limparHistorico();

        ControleRemoto controle = new ControleRemoto();

        // Instancia os 7 dispositivos da residencia
        Light luzSala = new Light("Sala");
        TV tv = new TV();
        Sound som = new Sound();
        CeilingFan ventilador = new CeilingFan();
        GarageDoor garagem = new GarageDoor();
        Hottub banheira = new Hottub();
        SecurityControl alarme = new SecurityControl();

        System.out.println("=== 1. Executando e salvando comandos (store) ===");
        controle.executarComando(new LightOnCommand(luzSala));
        controle.executarComando(new TvOnCommand(tv));
        controle.executarComando(new TvSetChannelCommand(tv, 12));
        controle.executarComando(new TvSetVolumeCommand(tv, 25));
        controle.executarComando(new SoundOnCommand(som));
        controle.executarComando(new SoundSetCdCommand(som));
        controle.executarComando(new SoundSetVolumeCommand(som, 15));
        controle.executarComando(new CeilingFanHighCommand(ventilador));
        controle.executarComando(new GarageDoorUpCommand(garagem));
        controle.executarComando(new HottubSetTemperatureCommand(banheira, 38));
        controle.executarComando(new HottubJetsOnCommand(banheira));
        controle.executarComando(new SecurityArmCommand(alarme));

        System.out.println("\n=== 2. PANE ELETRICA! Energia caiu e voltou ===");
        System.out.println("Iniciando restauracao automatica via load()...\n");

        // Novo controle apos reinicializacao do sistema
        ControleRemoto controlePosPane = new ControleRemoto();
        controlePosPane.restaurarAposPane();
    }
}
