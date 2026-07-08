package ru.qa.automation.ui.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.qa.automation.ui.model.Product;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class OtcSearchPage {

    private final SelenideElement searchInput = $("input[type='search'], input[placeholder*='Поиск'], input[placeholder*='Найти']");
    private final SelenideElement cityInput = $("input[placeholder*='город'], input[placeholder*='Город']");
    private final ElementsCollection productCards = $$("[data-testid*='product'], .product-card, .catalog-item, article, .search-result-item");

    public OtcSearchPage openMainPage(String baseUrl) {
        open(baseUrl);
        searchInput.shouldBe(visible);
        return this;
    }

    public OtcSearchPage search(String query, String city) {
        searchInput.shouldBe(enabled).setValue(query);

        if (cityInput.exists()) {
            cityInput.setValue(city);
            $$("[role='option'], .suggestions-suggestion, .dropdown-item")
                    .findBy(com.codeborne.selenide.Condition.text(city))
                    .click();
        }

        $$("button, a").findBy(text("Найти")).shouldBe(enabled).click();
        return this;
    }

    public List<Product> collectProductsFromCurrentPage() {
        productCards.shouldHave(CollectionCondition.sizeGreaterThan(0));
        List<Product> products = new ArrayList<>();

        for (SelenideElement card : productCards) {
            String name = card.$("a, [class*='title'], [class*='name']").getText();
            String price = card.$("[class*='price'], [class*='Price']").getText();

            if (!name.isBlank() && !price.isBlank()) {
                products.add(new Product(name, price));
            }
        }

        return products;
    }

    public OtcSearchPage goToSecondPage() {
        $$("a[aria-label='2'], a, button")
                .findBy(text("2"))
                .shouldBe(visible)
                .click();
        productCards.shouldHave(CollectionCondition.sizeGreaterThan(0));
        return this;
    }
}
