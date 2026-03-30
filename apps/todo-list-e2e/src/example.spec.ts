import { expect, test } from '@playwright/test';

test('has add todo button', async ({ page }) => {
  await page.goto('/');

  await expect(page.getByTestId('add-todo-btn').locator('button')).toContainText('+ Add new');
});
