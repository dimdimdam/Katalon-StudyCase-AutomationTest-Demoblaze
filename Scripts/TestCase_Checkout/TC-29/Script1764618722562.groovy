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

WebUI.navigateToUrl('https://www.demoblaze.com/')

WebUI.click(findTestObject('Object Repository/Page_STORE/a_320_hrefch'))

WebUI.click(findTestObject('Object Repository/Page_STORE/a_Product description_btn btn-success btn-lg'))

WebUI.waitForAlert(5)

WebUI.acceptAlert()

WebUI.click(findTestObject('Object Repository/Page_STORE/a_(current)_cartur'))

WebUI.click(findTestObject('Object Repository/Page_STORE/button_Total_btn btn-success'))

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_Name_name'), 'Andi')

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_Country_country'), 'Indonesia')

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_City_city'), 'Jakarta')

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_Credit card_card'), '12345')

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_Month_month'), '112221')

WebUI.setText(findTestObject('Object Repository/Page_STORE/input_Year_year'), '20251111')

WebUI.click(findTestObject('Object Repository/Page_STORE/button_Close_btn btn-primary'))

WebUI.closeBrowser()

