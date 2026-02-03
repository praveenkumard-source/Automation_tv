
import { PageFlow, ActionType, StepSubtype, LocatorSubtype } from '../types';

export const generateJavaCode = (page: PageFlow): string => {
  const methodName = page.name.toLowerCase().replace(/\s+/g, '') || 'fullAppFlow';
  
  let code = `public static void ${methodName}() throws Exception {\n`;
  code += `    Allure.step("Validate ${page.name} Screen");\n`;
  code += `    AndroidDriver driver = DriverManager.getDriver();\n`;
  code += `    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));\n\n`;

  page.steps.forEach((step) => {
    switch (step.type) {
      case ActionType.LOCATOR:
        let selector = '';
        if (step.subtype === LocatorSubtype.UI_AUTOMATOR) {
          selector = `AppiumBy.androidUIAutomator("${step.value}")`;
        } else if (step.subtype === LocatorSubtype.XPATH) {
          selector = `By.xpath("${step.value}")`;
        } else {
          selector = `AppiumBy.id("${step.value}")`;
        }

        if (step.actionValue === 'Click') {
          code += `    wait.until(ExpectedConditions.elementToBeClickable(${selector})).click();\n`;
        } else {
          code += `    WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(${selector}));\n`;
          code += `    Assert.assertTrue(el.isDisplayed(), "Element ${step.value} not visible");\n`;
        }
        break;

      case ActionType.WAIT:
        const unit = step.actionValue === 'ms' ? '' : ' * 1000';
        code += `    Thread.sleep(${step.value}${unit});\n`;
        break;

      case ActionType.CAPTURE:
        code += `    attach(driver, "${step.value}");\n`;
        break;

      case ActionType.STEP:
        const times = step.actionValue || '1';
        code += `    press(driver, AndroidKey.${step.subtype}, ${times});\n`;
        break;
    }
  });

  code += `\n    Allure.step("✅ ${page.name} Flow Completed");\n`;
  code += `}`;
  
  return code;
};

export const generateFullFile = (pages: PageFlow[]): string => {
  const className = "AutomationFlows";
  let content = `package com.framework.flows;

import com.framework.core.AppLauncher;
import com.framework.core.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class ${className} {

    private static void press(AndroidDriver driver, AndroidKey key, int times) {
        for (int i = 0; i < times; i++) {
            driver.pressKey(new KeyEvent(key));
        }
    }

    private static void attach(AndroidDriver driver, String name) throws Exception {
        File src = driver.getScreenshotAs(OutputType.FILE);
        Files.copy(src.toPath(), Path.of("C:/GrayTV/screenshots/" + name + ".png"));
        Allure.addAttachment(name, new ByteArrayInputStream(driver.getScreenshotAs(OutputType.BYTES)));
    }

`;

  pages.forEach(p => {
    content += `    ${generateJavaCode(p).split('\n').join('\n    ')}\n\n`;
  });

  content += `}`;
  return content;
};
