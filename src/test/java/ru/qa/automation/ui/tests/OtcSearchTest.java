package ru.qa.automation.ui.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.qa.automation.config.TestConfig;
import ru.qa.automation.ui.model.Product;
import ru.qa.automation.ui.steps.OtcSearchSteps;
import ru.qa.automation.ui.utils.ProductFileWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Tag("ui")
class OtcSearchTest {

    @BeforeAll
    static void setUpBrowser() {
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.browserSize = System.getProperty("browserSize", "1440x900");
        Configuration.timeout = 15_000;
    }

    @Test
    @DisplayName("OTC сохраняет найденные товары с первой и второй страниц")
    void shouldSaveProductsFromFirstTwoSearchPages() throws IOException {
        OtcSearchSteps searchSteps = new OtcSearchSteps();
        Path resultsFile = Path.of(TestConfig.getRequired("otc.results.file"));

        List<Product> products = searchSteps.searchProductsOnFirstTwoPages(
                TestConfig.getRequired("otc.base.url"),
                TestConfig.getRequired("otc.search.query"),
                TestConfig.getRequired("otc.search.slug"),
                TestConfig.getRequired("otc.search.city")
        );

        assertThat(products).isNotEmpty();
        ProductFileWriter.write(resultsFile, products);

        assertThat(resultsFile).exists().isRegularFile();
        assertThat(Files.readAllLines(resultsFile)).hasSameSizeAs(products);
    }
}
