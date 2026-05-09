package org.example.PageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        PageFactory.initElements(driver, this);
    }

    // =========================
    // LOCATOR
    // =========================

    @FindBy(xpath = "//div[@id='pokedex-search-banner']")
    private WebElement pokedexBanner;

    @FindBy(xpath = "//a[contains(.,'Pokédex')]")
    private WebElement pokedexMenu;

    @FindBy(xpath = "//input[@id='searchInput']")
    private WebElement searchInput;

    @FindBy(xpath = "//input[@id='search']")
    private WebElement searchButton;

    @FindBy(xpath = "//img[contains(@src,'025.png')]")
    private WebElement pokemonImage;

    @FindBy(xpath = "//a[contains(.,'Explore More Pokémon')]")
    private WebElement exploreButton;

    @FindBy(xpath = "//a[@id='loadMore']")
    private WebElement loadMoreButton;

    // =========================
    // VALIDATION
    // =========================

    public boolean isHomepageDisplayed() {

        try {
            wait.until(ExpectedConditions.visibilityOf(pokedexBanner));
            return pokedexBanner.isDisplayed();

        } catch (Exception e) {
            System.out.println("Homepage element not found");
            return false;
        }
    }

    // =========================
    // ACTION
    // =========================

    public void clickPokedexMenu() {
        clickElement(pokedexMenu);
    }

    public void enterPokemonName(String pokemonName) {
        inputText(searchInput, pokemonName);
    }

    public void clickSearchButton() {
        clickElement(searchButton);
    }

    public void selectPokemon() {
        waitUntilVisible(pokemonImage);
        scrollToElement(pokemonImage);
        clickElement(pokemonImage);
    }

    public void clickExploreButton() {
        waitUntilVisible(exploreButton);
        scrollToElement(exploreButton);
        clickElement(exploreButton);
    }

    public void scrollToExploreButton() {
        scrollToElement(exploreButton);
    }

    public boolean isLoadMoreDisplayed() {

        try {
            waitUntilVisible(loadMoreButton);
            return loadMoreButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollToLoadMore() {
        waitUntilVisible(loadMoreButton);
        scrollToElement(loadMoreButton);
    }

    // =========================
    // REUSABLE METHOD
    // =========================

    private void clickElement(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    private void inputText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    private void waitUntilVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void scrollToElement(WebElement element) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}