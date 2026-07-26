package ru.qa.automation.ui.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.qa.automation.ui.model.Product;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class OtcSearchPage {

    private String searchResultsUrl;

    private final ElementsCollection productCards = $$(".listItem_3zIzs, [class*='listItem_']");

    public OtcSearchPage openSearchResults(String baseUrl, String query, String searchSlug, String city) {
        if (city.isBlank()) {
            throw new IllegalArgumentException("Город поиска не задан в конфиге");
        }

        searchResultsUrl = buildSearchResultsUrl(baseUrl, searchSlug);
        open(searchResultsUrl);
        productCards.shouldHave(CollectionCondition.sizeGreaterThan(0));
        $("body").shouldHave(text(query));
        return this;
    }

    private String buildSearchResultsUrl(String baseUrl, String searchSlug) {
        String normalizedBaseUrl = baseUrl.endsWith("/")
                ? baseUrl.substring(0, baseUrl.length() - 1)
                : baseUrl;
        return normalizedBaseUrl + "/query/" + searchSlug;
    }

    public List<Product> collectProductsFromCurrentPage() {
        productCards.shouldHave(CollectionCondition.sizeGreaterThan(0));
        List<Product> products = new ArrayList<>();

        for (SelenideElement card : productCards) {
            String name = normalizeText(card.$("a.name_2D3SN, a[class*='name_']").getText());
            String price = normalizeText(card.$(".price_i9KTP, [class*='price_']").getText());

            if (!name.isBlank() && !price.isBlank()) {
                products.add(new Product(name, price));
            }
        }

        return products;
    }

    public OtcSearchPage goToSecondPage() {
        open(searchResultsUrl + "?p=2");
        productCards.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return this;
    }

    private String normalizeText(String text) {
        return text.replaceAll("\\s+", " ").trim();
    }
}
