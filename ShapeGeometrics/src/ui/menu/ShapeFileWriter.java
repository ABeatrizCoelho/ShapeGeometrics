package ui.menu;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.google.gson.Gson;
import shape.Shape;

public class ShapeFileWriter {

    private static final String FILE_NAME = "shapes.txt";

    public static void saveToFile(List<Shape> shapes) {
        if (shapes == null || shapes.isEmpty()) {
            throw new RuntimeException("A lista de formas está vazia. Nada para salvar!");
        }

        Gson gson = new Gson();
        File file = new File(FILE_NAME);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
            for (Shape shape : shapes) {
                String json = gson.toJson(shape);
                writer.append(shape.getClass().getName() + json);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar arquivo: " + e.getMessage(), e);
        }
    }

    public static String getFilePath() {
        return new File(FILE_NAME).getAbsolutePath();
    }
}
