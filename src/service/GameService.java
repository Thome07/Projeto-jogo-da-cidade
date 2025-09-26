package service;

import model.MapOfTheGame;

public class GameService {
    private MapOfTheGame map;
    public GameService(MapOfTheGame map) {
        this.map = map;
    }

    public void startGame() {
        map.preencherMapa();
        map.mostrarMapa();
    }
}
