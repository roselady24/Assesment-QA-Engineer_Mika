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

WebUI.waitForElementVisible(findTestObject('Page_Swag Labs/input_Swag Labs_user-name'), 10)

WebUI.setText(findTestObject('Page_Swag Labs/input_Swag Labs_user-name'), 'standard_user')

WebUI.setText(findTestObject('Page_Swag Labs/input_Swag Labs_password'), 'secret_sauce')

WebUI.click(findTestObject('Page_Swag Labs/input_Swag Labs_login-button'))

WebUI.click(findTestObject('Page_Swag Labs/a_Swag Labs_shopping_cart_link'))

String chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'

Random random = new Random()

String firstName = (1..5).collect({ 
        chars[random.nextInt(chars.length())]
    }).join()

String lastName = (1..5).collect({ 
        chars[random.nextInt(chars.length())]
    }).join()

String postalCode = String.valueOf(10000 + random.nextInt(89999))

// CLICK CHECKOUT
WebUI.click(findTestObject('Page_Swag Labs/button_Checkout'))

// FILL CHECKOUT INFORMATION
WebUI.setText(findTestObject('Page_Swag Labs/input_Checkout Your Information_first-name'), firstName)

WebUI.setText(findTestObject('Page_Swag Labs/input_Checkout Your Information_last-name'), lastName)

WebUI.setText(findTestObject('Page_Swag Labs/input_Checkout Your Information_postal-code'), postalCode)

// CLICK CONTINUE
WebUI.click(findTestObject('Page_Swag Labs/input_Cancel_continue'))

// CLICK FINISH
WebUI.click(findTestObject('Page_Swag Labs/button_Finish'))

// VALIDATION 1
// Verify checkout completed successfully
WebUI.verifyElementPresent(findTestObject('Page_Swag Labs/h2_Thank you for your order'), 10)

// VALIDATION 2
// Verify success message
WebUI.verifyElementText(findTestObject('Page_Swag Labs/h2_Thank you for your order'), 'Thank you for your order!')

// CLICK BACK HOME
WebUI.click(findTestObject('Page_Swag Labs/button_Back Home'))

// VALIDATION 3
// Verify redirected back to product page
WebUI.verifyMatch(WebUI.getUrl(), 'https://www.saucedemo.com/inventory.html', false)

// CLOSE BROWSER
WebUI.closeBrowser()

driver.quit()

