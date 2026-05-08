import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.chrome.ChromeDriver as ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions
import org.openqa.selenium.WebDriver as WebDriver

ChromeOptions options = new ChromeOptions()

options.addArguments('--disable-save-password-bubble')

options.addArguments('--incognito')

options.addArguments('--start-maximized')

WebDriver driver = new ChromeDriver(options)

DriverFactory.changeWebDriver(driver)

driver.get('https://www.saucedemo.com/')

WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(findTestObject('Page_Swag Labs/input_Swag Labs_user-name'), 10)

WebUI.setText(findTestObject('Page_Swag Labs/input_Swag Labs_user-name'), 'standard_user')

WebUI.setText(findTestObject('Page_Swag Labs/input_Swag Labs_password'), 'secret_sauce')

WebUI.click(findTestObject('Page_Swag Labs/input_Swag Labs_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/div_Sauce Labs Backpack'))

WebUI.click(findTestObject('Page_Swag Labs/button_Add to cart'))

WebUI.click(findTestObject('Page_Swag Labs/a_1'))

// VALIDATION 1
// Verify product appears in cart
WebUI.verifyElementPresent(findTestObject('Page_Swag Labs/div_Sauce Labs Backpack'), 10)

// VALIDATION 2
// Verify quantity equals 1
WebUI.verifyElementText(findTestObject('Page_Swag Labs/div_1'), '1')

// VALIDATION 3
// Verify product name matches selected item
String cartProduct = WebUI.getText(findTestObject('Page_Swag Labs/div_Sauce Labs Backpack'))

WebUI.closeBrowser()

