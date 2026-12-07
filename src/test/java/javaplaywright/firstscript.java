package javaplaywright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class firstscript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("1. Starting Playwright...");
		Playwright playwright = Playwright.create();
		
		System.out.println("2. Launching Chrome...");
		Browser browser = playwright.chromium().launch(
			new BrowserType.LaunchOptions()
				.setChannel("chrome") // Change to "msedge" if you don't have Chrome
				.setHeadless(false)
		);
		
		System.out.println("3. Opening page...");
		Page page = browser.newPage();
		page.navigate("https://playwright.dev");
		System.out.println("4. Page Title: " + page.title());
		page.close();
		browser.close();
		playwright.close();
	

	}

}
