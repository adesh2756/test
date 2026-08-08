package com.test.selenium;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
public class Exp4b {
    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.google.com");
            Thread.sleep(3000);
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            BufferedImage fullImage = ImageIO.read(screenshot);
            File folder = new File("C:\\SeleniumScreenshots");
            if (!folder.exists()) {
                folder.mkdirs();
            }
            int width = Math.min(800, fullImage.getWidth());
            int height = Math.min(600, fullImage.getHeight());
            BufferedImage currentArea = fullImage.getSubimage(0, 0, width, height);
            File currentFile = new File("C:\\SeleniumScreenshots\\current_google_area.png");
            ImageIO.write(currentArea, "png", currentFile);
            System.out.println("Current screenshot saved:");
            System.out.println(currentFile.getAbsolutePath());
            File baselineFile = new File("C:\\SeleniumScreenshots\\baseline_google_area.png");
            if (!baselineFile.exists()) {
                System.out.println("Baseline image not found.");
                System.out.println("Rename current_google_area.png to baseline_google_area.png");
            } else {
                BufferedImage baseline = ImageIO.read(baselineFile);
                double similarity = compareImages(baseline, currentArea);
                System.out.println("Image Similarity : " + similarity + "%");
                if (similarity >= 95) System.out.println("BITMAP CHECKPOINT : TEST PASS");
                else System.out.println("BITMAP CHECKPOINT : TEST FAIL");
            }
        } finally {
            driver.quit();
        }
    }
    public static double compareImages(BufferedImage img1, BufferedImage img2) {
        if (img1.getWidth() != img2.getWidth() ||
                img1.getHeight() != img2.getHeight()) {
            return 0;
        }
        long totalPixels = (long) img1.getWidth() * img1.getHeight();
        long samePixels = 0;
        for (int x = 0; x < img1.getWidth(); x++) {
            for (int y = 0; y < img1.getHeight(); y++) {
                if (img1.getRGB(x, y) == img2.getRGB(x, y)) {
                    samePixels++;
                }
            }
        }
        return ((double) samePixels / totalPixels) * 100;
    }
}