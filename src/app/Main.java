package app;

import config.Injector;


public class Main {
    public static void main(String[] args) {
        var injector = new Injector();
        injector.getAppController().init();

    }
}