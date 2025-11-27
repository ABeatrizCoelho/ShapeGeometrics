package ui.console;

import java.util.InputMismatchException;
import java.util.Scanner;

public abstract class AbstractShapeReader {
	
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String INVALID_VALUE_MESSAGE = "O valor não pode ser negativo.";
    private static final String ERROR_MESSAGE = "Erro: ";

    protected static final Scanner SCANNER = new Scanner(System.in);

    public static float inputMessage(String message) {
        float value = -1;

        do {
            try {
                System.out.println(message);
                value = SCANNER.nextFloat();

                if (value < 0) {
                    System.out.println(INVALID_VALUE_MESSAGE);
                }

            } catch (InputMismatchException e) {
                System.out.println(ERROR_MESSAGE + e.getMessage());
            }
            SCANNER.nextLine();
        } while (value < 0);

        return value;
    }
}
