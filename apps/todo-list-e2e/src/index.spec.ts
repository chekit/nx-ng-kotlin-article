import { expect, test } from '@playwright/test';

test('index has "Add new" button', async ({ page }) => {
  await page.goto('/');

  await expect(page.getByTestId('add-todo-btn').locator('button')).toContainText('+ Add new');
});

test('"Add new" button click opens form', async ({ page }) => {
  await page.goto('/');

  await expect(page.getByTestId('todo-form')).toBeHidden();

  const addNewBtn = page.getByTestId('add-todo-btn').locator('button');

  await addNewBtn.click();

  await expect(page.getByTestId('todo-form')).toBeVisible();
});
