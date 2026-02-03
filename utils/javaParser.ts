
import { ActionType, AutomationStep, LocatorSubtype, WaitSubtype, StepSubtype } from '../types';

export const parseJavaCodeToSteps = (code: string): AutomationStep[] => {
  const steps: AutomationStep[] = [];
  const lines = code.split('\n');

  lines.forEach((line) => {
    const trimmed = line.trim();

    // 1. Match Locators (Click or Visible)
    // Regex matches: wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.androidUIAutomator("..."))).click();
    const locatorMatch = trimmed.match(/wait\.until\(ExpectedConditions\.(elementToBeClickable|visibilityOfElementLocated)\((?:AppiumBy|By)\.(androidUIAutomator|xpath|id)\("([^"]*)"\)\)\)(?:\.click\(\))?;?/);
    if (locatorMatch) {
      const [_, condition, type, value] = locatorMatch;
      steps.push({
        id: Math.random().toString(36).substr(2, 9),
        type: ActionType.LOCATOR,
        subtype: type === 'androidUIAutomator' ? LocatorSubtype.UI_AUTOMATOR : (type === 'xpath' ? LocatorSubtype.XPATH : LocatorSubtype.ID),
        value: value,
        actionValue: condition === 'elementToBeClickable' ? 'Click' : 'Visible'
      });
      return;
    }

    // 2. Match Waits
    const waitMatch = trimmed.match(/Thread\.sleep\((\d+)(?:\s*\*\s*1000)?\);?/);
    if (waitMatch) {
      const msValue = parseInt(waitMatch[1]);
      const isSec = trimmed.includes('* 1000');
      steps.push({
        id: Math.random().toString(36).substr(2, 9),
        type: ActionType.WAIT,
        subtype: isSec ? WaitSubtype.SEC : WaitSubtype.MS,
        value: waitMatch[1],
        actionValue: isSec ? 'sec' : 'ms'
      });
      return;
    }

    // 3. Match Captures
    const captureMatch = trimmed.match(/attach\(driver, "([^"]*)"\);?/);
    if (captureMatch) {
      steps.push({
        id: Math.random().toString(36).substr(2, 9),
        type: ActionType.CAPTURE,
        subtype: 'Image',
        value: captureMatch[1],
        actionValue: 'Auto'
      });
      return;
    }

    // 4. Match DPAD Steps
    const stepMatch = trimmed.match(/press\(driver, AndroidKey\.(\w+), (\d+)\);?/);
    if (stepMatch) {
      steps.push({
        id: Math.random().toString(36).substr(2, 9),
        type: ActionType.STEP,
        subtype: stepMatch[1],
        value: '',
        actionValue: stepMatch[2] + 'x'
      });
      return;
    }
  });

  return steps;
};
