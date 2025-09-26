package model;

public class MapOfTheGame {
    private String[][] map = new String[100][100];

    public void preencherMapa() {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = "X";

            }
        }
    }

    public void mostrarMapa() {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j]);
            }
            System.out.println();
        }
    }
}
