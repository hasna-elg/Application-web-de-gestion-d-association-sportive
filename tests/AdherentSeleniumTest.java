package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdherentSeleniumTest {

    public static void main(String[] args) {
 
        System.setProperty("webdriver.chrome.driver", "src/main/resources/drivers/chromedriver.exe");


        WebDriver driver = new ChromeDriver();

        try {

            driver.get("http://localhost:8080/adherents");

            // AJOUTER UN ADHÉRENT
            driver.findElement(By.name("nom")).sendKeys("Dupont");
            driver.findElement(By.name("prenom")).sendKeys("Jean");
            driver.findElement(By.name("dateNaissance")).sendKeys("1990-01-01");
            driver.findElement(By.name("adresse")).sendKeys("10 rue de Paris");
            driver.findElement(By.name("codePostal")).sendKeys("75001");
            driver.findElement(By.name("ville")).sendKeys("Paris");
            driver.findElement(By.name("email")).sendKeys("jean.dupont@example.com");
            driver.findElement(By.name("telephone")).sendKeys("0601020304");
            driver.findElement(By.name("datePaiementCotisation")).sendKeys("2025-01-18");


            driver.findElement(By.name("groupeId")).sendKeys("1"); 


            driver.findElement(By.tagName("button")).click();


            if (driver.getPageSource().contains("Dupont")) {
                System.out.println("Adhérent ajouté avec succès !");
            } else {
                System.out.println("Erreur lors de l'ajout de l'adhérent.");
                return; 
            }


            driver.findElement(By.xpath("//tr[td[contains(text(),'Dupont')]]//button[@class='btn btn-sm btn-danger']")).click();

            
            Thread.sleep(2000);

            
            if (!driver.getPageSource().contains("Dupont")) {
                System.out.println("Adhérent supprimé avec succès !");
            } else {
                System.out.println("Erreur lors de la suppression de l'adhérent.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
          
            driver.quit();
        }
    }
}
