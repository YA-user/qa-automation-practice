package ru.qa.automation.ui.utils;

import ru.qa.automation.ui.model.Product;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class ProductFileWriter {

    private ProductFileWriter() {
    }

    public static void write(Path filePath, List<Product> products) {
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }

            List<String> lines = products.stream()
                    .map(product -> product.name() + ", " + product.price())
                    .toList();

            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException("Не удалось записать товары в файл " + filePath, exception);
        }
    }
}
