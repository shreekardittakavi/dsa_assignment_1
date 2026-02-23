import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BrowserNavigation nav = new BrowserNavigation();
        
        Scanner scan = new Scanner(System.in);
        boolean run = true;
        while(run) {
            String input = scan.nextLine();
            switch (input) {
                case "visit":
                    System.out.print("\nEnter a URL: ");
                    String url = scan.nextLine();
                    System.out.println("\nVisited " + nav.visitWebsite(url));
                    break;
                case "back":
                    System.out.println("\nWent back to " + nav.goBack());
                    break;
                case "forward":
                    System.out.println("\nWent forward to " + nav.goForward());
                    break;
                case "history":
                    nav.showHistory();
                    System.out.println("\nShowed browser history");
                    break;
                case "clear":
                    nav.clearHistory();
                    System.out.println("\nCleared history");
                    break;
                case "close":
                    nav.closeBrowser();
                    run = false;
                    System.out.println("\nClosed browser");
                    break;
                case "restore":
                    nav.restoreLastSession();
                    System.out.println("\nRestored last session");
                    break;
                default:
                    System.out.println("\nInvalid command");
                    break;
            }
        }
        scan.close();
    }
}
