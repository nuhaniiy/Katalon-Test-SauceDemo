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

'login'
WebUI.callTestCase(findTestCase('Test Cases/AUTH/SITTC001- login dengan username dan passwordyang valid'), [:], FailureHandling.STOP_ON_FAILURE)

'add to cart'
WebUI.click(findTestObject('Object Repository/Product/add to cart button'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Product/item name'), 0)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Product/buton tambah 2 prod'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Product/item name'), 0)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Product/klik icon cart'))

WebUI.takeScreenshot()

'checkout'

WebUI.click(findTestObject('Object Repository/Product/button cekout'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Product/tittle your cart'), 0)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/Product/input first name'), 'nurul')

WebUI.setText(findTestObject('Object Repository/Product/input last name'), 'handayani')

WebUI.setText(findTestObject('Object Repository/Product/input codepost'), 'abc1234')

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Product/button continue your info'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Product/title checkout overview'), 0)

WebUI.takeScreenshot()

WebUI.click(findTestObject('Object Repository/Product/button finish'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Product/tittle cekout complete'), 0)

WebUI.takeScreenshot()