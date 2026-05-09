package step_definitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.PageObject.SearchPage;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
public class SearchSteps {
    private final WebDriver driver = Hooks.driver;
    private final SearchPage searchPage = new SearchPage(driver);
    @Given("User open the web pokemon")
    public void userOpenTheWebPokemon() {

        Assert.assertTrue(
                "Homepage Pokemon is not displayed",
                searchPage.isHomepageDisplayed()
        );
    }

    @When("User click CTA {string}")
    public void userClickCTA(String menu) {

        if (menu.equalsIgnoreCase("Pokedex")) {
            searchPage.clickPokedexMenu();
        } else {
            Assert.fail("CTA menu not found: " + menu);
        }
    }

    @When("User type {string}")
    public void userType(String pokemonName) {
        searchPage.enterPokemonName(pokemonName);
    }

    @Then("User click search button")
    public void userClickSearchButton() {
        searchPage.clickSearchButton();
    }

    @When("User click item pikachu")
    public void userClickItemPikachu() {
        searchPage.selectPokemon();
    }

    @Then("User scrolling down to show all the details")
    public void userScrollingDownToShowAllTheDetails() {
        searchPage.scrollToExploreButton();
    }

    @Then("User scrolling down to show all pokemon")
    public void userScrollingDownToShowAllPokemon() {
        searchPage.scrollToLoadMore();
    }

    @Then("User validate button load more")
    public void userValidateButtonLoadMore() {
        Assert.assertTrue(
                "Load More button is not displayed",
                searchPage.isLoadMoreDisplayed()
        );
    }

    @When("User click button Explore more pokemon")
    public void userClickButtonExploreMorePokemon() {
        searchPage.clickExploreButton();
    }
}