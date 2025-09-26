package config;

import app.AppController;
import model.MapOfTheGame;
import service.GameService;
import ui.ClientInput;
import ui.Interfaces;

public class Injector {

    // Dependências já criadas
    private final MapOfTheGame map;
    private final GameService gameService;
    private final Interfaces interfaces;
    private final ClientInput clientInput;

    public Injector() {
        // Cria as instâncias
        map = createMap();
        gameService = createGameService(map);
        interfaces = createInterfaces();
        clientInput = createClientInput();
    }

    // Métodos privados para criar dependências
    private MapOfTheGame createMap() {
        return new MapOfTheGame();
    }

    private GameService createGameService(MapOfTheGame map) {
        return new GameService(map);
    }

    private Interfaces createInterfaces() {
        return new Interfaces();
    }

    private ClientInput createClientInput() {
        return new ClientInput();
    }

    // Metodo público que retorna o controller já configurado
    public AppController getAppController() {
        return new AppController(interfaces, clientInput, gameService);
    }
}
