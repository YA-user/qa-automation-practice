package ru.qa.automation.ui.tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import ru.qa.automation.config.TestConfig;
import ru.qa.automation.ui.model.Product;
import ru.qa.automation.ui.pages.OtcSearchPage;
import ru.qa.automation.ui.utils.ProductFileWriter;

import java.nio.file.Path;
import java.util.ArrayList;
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
    void shouldSaveProductsFromFirstTwoSearchPages() {
        OtcSearchPage searchPage = new OtcSearchPage();
        List<Product> products = new ArrayList<>();

        searchPage.openMainPage(TestConfig.get("otc.base.url"))
                .search(TestConfig.get("otc.search.query"), TestConfig.get("otc.search.city"));

        products.addAll(searchPage.collectProductsFromCurrentPage());
        products.addAll(searchPage.goToSecondPage().collectProductsFromCurrentPage());

        assertThat(products).isNotEmpty();
        ProductFileWriter.write(Path.of(TestConfig.get("otc.results.file")), products);
    }
}
