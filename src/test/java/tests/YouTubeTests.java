package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ChannelPage;
import pages.HomePage;
import pages.SearchPage;
import pages.VideoPage;
import utils.DataGenerator;

public class YouTubeTests extends BaseTest {
    private String expectedTitle = "YouTube";
    private String expectedPopUpButtonText = "Увійти";

    @Test(description = "Підписатися на канал незалогіненим")
    public void subscribeWhileLogOutTest(){
        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = new SearchPage(driver);
        VideoPage videoPagePage = new VideoPage(driver);
        ChannelPage channelPage = new ChannelPage(driver);

        homePage
                .openHomePage()
                .getCookieFragment()
                .dismissCookies();

       Assert.assertEquals(expectedTitle, homePage.getPageTitle(),
               "Назва вкладки не збігається з очікуваною" + expectedTitle);

       homePage
               .getHeaderFragment()
               .enterTextInSearchBar(DataGenerator.generateSearchQuery())
               .clickSearchQueryByIndex(2);

       searchPage
               .scrollToVideoByIndex(4)
               .clickOnThumbnailByIndex(4);

       String expectedChannelName = videoPagePage.getChannelName();

       videoPagePage
               .clickOnChannelAvater();

       Assert.assertEquals(expectedChannelName, channelPage.getChannelName(),
               "Назва каналу не збігається з очікуваною" + expectedChannelName);

       channelPage
               .clickSubscribeButton();

       Assert.assertEquals(expectedPopUpButtonText, channelPage.getSignInPopUpFragment().getSignInButtonText(),
               "Текст кнопки не збігається з очікуваним" + expectedPopUpButtonText);

    }
}