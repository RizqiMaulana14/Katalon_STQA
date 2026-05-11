import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:3000/')

WebUI.click(findTestObject('Page_Bentilzone Restaurant/p_Login'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/p_Sign Up'))

WebUI.setText(findTestObject('Page_Bentilzone Restaurant/input_Email address'), 'Makan @gmail.com')

WebUI.setEncryptedText(findTestObject('Page_Bentilzone Restaurant/input_Password'), 'p4y+y39Ir5NFcThGcu0TGgXSwFDtc+++gUDt1q+hs9SzXsuTJYrh9mJhG5+D36U0jP0o10/eiG7q8Pnzk8gn+GV30odSkxuUFgPh159ABYROvwRASNhDzPZHYadl8kJXQ6k87NdOWia8uKy7YcugwJIFC4HhsIMvotWMBx/EAaf7pjLvUOXdbcUeMMXOncEZurCPHREzDqGrookO2pS1k/Fm9JBLYXdXzYBap0YhJ6eoi9sHwFUBUd8HJesVmWt8ufh/FAZxCmPkvFWlva3gZaNIpbzutJBBt7blDR+dlBGWOwPdvgM8zFynlJzbI76WOixrl+4NG19NkONYxA9KyogaEPLpxw9Iw0Y4qIYMSZmrFObw1vE8zqn71KQTw25/P/Yb+uijRi2BMBNSlF5A7WJ63KSgqZTlwpNvftDqOp8HVx3UaCmaPCXQ7Qr4H9h4ur8tm040YXv+NqR/Nc01Ecb1MJW9cfZce4H+tw3Ck3gH5byjl/XcNQEm2g3piCWpYPRfSo9vH7/I/0Fd1yKoE2A/tLdOkzBcWUsJChliw/lklUicrH68hrm+oy7RilD60QpUJ6g0FrS5A2vjb3eeSFDfEBWq8Z2A2ykTmayqX3u2p2Qz9gtaaAjbS0rDpiY3Zs53PqoIpFI=')

WebUI.click(findTestObject('Page_Bentilzone Restaurant/p_Sign Up_1'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/div_Firebase_ Error (auth_invalid-email)'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/div_Error Creating account, Please try again'))

