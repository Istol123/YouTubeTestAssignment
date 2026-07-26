    package fragments;

    import io.qameta.allure.Step;
    import org.openqa.selenium.WebDriver;
    import pages.BasePage;

    public class HeaderFragment extends BasePage {
        private final String SEARCHBAR = "//input[@name='search_query']";
        private final String SERCHLIST_ELEMENTS = " //div[@id='i0']/div[@role='presentation']";

        public HeaderFragment(WebDriver driver){
            super(driver);
        }

        @Step("Ввід тексту в поле пошук")
        public HeaderFragment enterTextInSearchBar(String text){
            waitElementIsVisible(SEARCHBAR).sendKeys(text);
            return this;
        }

        @Step("Клікає на пошуковий запит по індексу")
        public HeaderFragment clickSearchQueryByIndex( int index) {
            waitElementToBeClickable(String.format("(%s)[%d]",SERCHLIST_ELEMENTS, index)).click();
            return this;
        }
    }
