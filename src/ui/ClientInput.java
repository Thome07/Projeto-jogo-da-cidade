package ui;

import java.util.Scanner;

public class ClientInput {
    private final Scanner scanner = new Scanner(System.in);
    public int pegarInt(int intervaloMin, int intervaloMax) {
        while (true) {
            String userChoice = scanner.nextLine();

            try {
                int userChoiceInInt = Integer.parseInt(userChoice);
                if (userChoiceInInt < intervaloMin || userChoiceInInt > intervaloMax) {
                    System.out.printf("O numero passado está fora do intervalo de %s e %s",intervaloMin, intervaloMax);
                    continue;
                }
                return userChoiceInInt;
            } catch (NumberFormatException e) {
                System.out.println("O valor passado não é um numero inteiro");
            }
        }


    }
}
