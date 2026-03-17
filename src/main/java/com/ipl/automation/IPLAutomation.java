package com.ipl.automation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.opentelemetry.sdk.common.internal.DaemonThreadFactory;

public class IPLAutomation {
	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://www.iplt20.com/points-table/men/2025");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		By tableLocator = By.className("ih-td-tab");
		WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(tableLocator));
		By tbodyLocator = By.id("pointsdata");
		WebElement tbody = table.findElement(tbodyLocator);

		By tableRowLocator = By.tagName("tr");
		List<WebElement> tableRow = tbody.findElements(tableRowLocator);
		System.out.println(tableRow.size());

		List<TeamPojo> teamList = new ArrayList<TeamPojo>();
		for (WebElement row : tableRow) {
			By tableDataRowlocator = By.tagName("td");
			List<WebElement> tableDataListRow = row.findElements(tableDataRowlocator);

			int pts = Integer.parseInt(tableDataListRow.get(10).getText());
			double nrr = Double.parseDouble(tableDataListRow.get(7).getText());
			TeamPojo teamdata = new TeamPojo(tableDataListRow.get(0).getText(), tableDataListRow.get(2).getText(), nrr,
					pts);
			teamList.add(teamdata);
		}
		int maxpoints = teamList.stream().mapToInt(i -> i.getPoints()).max().orElse(0);
		System.out.println("Max Points in Table is:" + " " + maxpoints);

		TeamPojo team = teamList.stream().filter(i -> i.getPoints() == maxpoints)
				.max(Comparator.comparingDouble(i -> i.getNrr())).orElse(null);
		System.out.println(team);

	}

}
