package ru.qa.automation.ui.steps;

import ru.qa.automation.ui.model.Product;
import ru.qa.automation.ui.pages.OtcSearchPage;

import java.util.ArrayList;
import java.util.List;

public class OtcSearchSteps {

    private final OtcSearchPage searchPage = new OtcSearchPage();

    public List<Product> searchProductsOnFirstTwoPages(String baseUrl, String query, String searchSlug, String city) {
        List<Product> products = new ArrayList<>();

        searchPage.openSearchResults(baseUrl, query, searchSlug, city);

        products.addAll(searchPage.collectProductsFromCurrentPage());
        products.addAll(searchPage.goToSecondPage().collectProductsFromCurrentPage());

        return products;
    }
}
