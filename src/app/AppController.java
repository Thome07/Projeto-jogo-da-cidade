package app;

import model.MapOfTheGame;
import service.GameService;
import ui.ClientInput;
import ui.Interfaces;

public class AppController {
    private final Interfaces interfaces;
    private final ClientInput clientInput;
    private GameService gameService;

    public AppController(Interfaces interfaces, ClientInput clientInput, GameService gameService) {
        this.interfaces = interfaces;
        this.clientInput = clientInput;
        this.gameService = gameService;
    }

    public void init() {
        boolean running = true;

        while (running) {
            interfaces.menuInicial();
            int userChoise = clientInput.pegarInt(1,4);
            switch (userChoise) {
                case 1 -> {handlerIniciarNovoJogo();}
                case 2 -> {}
                case 3 -> {}
                case 4 -> {}

            }
        }

    }

    public void handlerIniciarNovoJogo() {
        gameService.startGame();
    }



}
