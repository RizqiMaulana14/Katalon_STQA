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

WebUI.setText(findTestObject('Page_Bentilzone Restaurant/input_Email address'), 'abang@gmail.com')

WebUI.setEncryptedText(findTestObject('Page_Bentilzone Restaurant/input_Password'), 'UJKScDOUR6v+bkAe3f6MSQ==')

WebUI.click(findTestObject('Page_Bentilzone Restaurant/p_Sign in'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/a_Menu'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/div_Add to cart'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/path_path'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/path_path_1'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/button_Checkout 44174.00'))

WebUI.selectOptionByValue(findTestObject('Page_Bentilzone Restaurant/select_Select Provider'), 'MTN', false)

WebUI.setText(findTestObject('Page_Bentilzone Restaurant/input_Enter your name'), 'Abang Jago')

WebUI.setText(findTestObject('Page_Bentilzone Restaurant/input_Enter your number'), '1234567890')

WebUI.setText(findTestObject('Page_Bentilzone Restaurant/input_Enter your name'), '')

WebUI.click(findTestObject('Page_Bentilzone Restaurant/button_Checkout 44174.00'))

WebUI.click(findTestObject('Page_Bentilzone Restaurant/div_Order completed successfuly with payment. Th'))

