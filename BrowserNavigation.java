import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BrowserNavigation {
    private BrowserQueue<String> history;
    private BrowserStack<String> backStack;
    private BrowserStack<String> forwardStack;
    private String currentPage = "";

    public BrowserNavigation() {
        history = new BrowserQueue<String>();
        backStack = new BrowserStack<String>();
        forwardStack = new BrowserStack<String>();
    }

    public String visitWebsite(String url) {
        if (!currentPage.equals(""))
            backStack.push(currentPage);
        currentPage = url;
        history.enqueue(currentPage);
        forwardStack.clear();
        return currentPage;
    }

    public String goBack() {
        if (backStack.isEmpty())
            throw new java.util.EmptyStackException();
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        return currentPage;
    }

    public String goForward() {
        if (forwardStack.isEmpty())
            throw new java.util.EmptyStackException();
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        return currentPage;
    }

    public void showHistory() {
        for (String page : history) {
            System.out.println(page);
        }
    }

    public void clearHistory() {
        history.clear();
    }

    public void closeBrowser() {
        // Back stack
        try {
            FileWriter writer = new FileWriter("session_data.txt");
            writer.write("Current\n");
            writer.write(currentPage + "\n");
            while (!backStack.isEmpty())
                writer.write(backStack.pop() + "\n");
            writer.write("Back\n");
            while (!forwardStack.isEmpty())
                writer.write(forwardStack.pop() + "\n");
            writer.write("Forward\n");
            writer.write("History\n");
            while (!history.isEmpty())
                writer.write(history.dequeue() + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("A file opening error has occurred");
            e.printStackTrace();
        }
    }

    public void restoreLastSession() {
        // Read stack session
        try {
            File f = new File("session_data.txt");
            Scanner Reader = new Scanner(f);
            String top = Reader.nextLine();
            if (!top.equals("Current")) {
                Reader.close();
                throw new FileNotFoundException();
            }

            currentPage = Reader.nextLine();

            BrowserStack<String> readStack = new BrowserStack<String>();
            boolean pushStack = true;
            while (Reader.hasNextLine()) {
                String data = Reader.nextLine();
                if (data.equals("Forward")) {
                    pushStack = false;
                    continue;
                }
                if (pushStack) {
                    readStack.push(data);
                    continue;
                }
                history.enqueue(data);
            }

            int readSize = readStack.size();
            boolean pushForward = true;
            for (int i = 0; i < readSize; i++) {
                String ele = readStack.pop();
                if (ele.equals("Back")) {
                    pushForward = false;
                    continue;
                }
                if (pushForward) {
                    forwardStack.push(ele);
                    System.out.println("forward stack in order: " + ele);
                } else {
                    backStack.push(ele);
                    System.out.println("back stack in order: " + ele);
                }
            }
            Reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error has occurred reading the file");
            e.printStackTrace();
        }
    }
}
