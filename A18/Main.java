package A18;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Recommendation> recommendations = new ArrayList<Recommendation>();

    public static void main(String[] args) {
        while (true) {
            midPrint("[0] view recommendations");
            midPrint("[1] add recommendation");
            midPrint("[2] clone recommendation");
            midPrint("[3] modify recommendation");
            int choise = readUserInt();
            switch (choise) {
                case 0:
                    viewRecommendations();
                    break;
                
                case 1:
                    addRecommendation();
                    break;

                case 2:
                    cloneRecommendation();
                    break;

                case 3:
                    modifyRecommendation();
                    break;
                default:
                    break;
            }
        }
    }

    private static void print(String text) {
        startPrint();
        midPrint(text);
        endPrint();
    }

    private static void startPrint() {
        System.out.println("***********************");
    }

    private static void midPrint(String text) {
        System.out.println(text);
    }

    private static void endPrint() {
        System.out.println("***********************");
    }

    private static void viewRecommendations() {
        String recommendationList = "";
        for (Recommendation recommendation : recommendations) {
            recommendationList += recommendation.getTargetAudience() + "\n";
        }
        if (recommendationList == "") {
            print("No recommendations");
        } else {
            print("Recommendations: \n" + recommendationList);
        }
    }

    private static void addRecommendation() {
        startPrint();
        midPrint("Set target audience:\n");
        String targetAudience = readUserString();
        midPrint("[" + targetAudience + "] set initial number of books:\n");
        int bookNum = readUserInt();
        ArrayList<Book> newBooks = new ArrayList<Book>();
        String author;
        String title;
        String genre;
        while (bookNum > 0) {
            midPrint("[" + targetAudience + "] set book author:\n");
            author = readUserString();
            midPrint("[" + targetAudience + "] set book title:\n");
            title = readUserString();
            midPrint("[" + targetAudience + "] set book genre:\n");
            genre = readUserString();
            midPrint("[" + targetAudience + "] new book " + title + " added");
            newBooks.add(new Book(author, title, genre));
            bookNum--;
        }
        midPrint("[" + targetAudience + "] created");
        endPrint();
        recommendations.add(new Recommendation(targetAudience, newBooks));
    }

    private static void cloneRecommendation() {
        startPrint();
        for (int i = 0; i < recommendations.size(); i++) {
            midPrint("[" + i + "]" + recommendations.get(i).getTargetAudience());
        }
        midPrint("select recommendation to clone:\n");
        recommendations.add(recommendations.get(readUserInt()).clone());
        midPrint("recommendation cloned");
        endPrint();
    }

    private static void modifyRecommendation() {
        startPrint();
        midPrint("select a recommendation to modify");
        for(int i = 0; i < recommendations.size(); i++) {
            midPrint("[" + i + "]" + recommendations.get(i).getTargetAudience());
        }
        int choise = readUserInt();
        Recommendation recommendation = recommendations.get(choise);
        midPrint("[" + recommendation.getTargetAudience() + "] selected");
        boolean run = true;
        while (run) {
            midPrint("[0] Stop modifying");
            midPrint("[1] remove book");
            midPrint("[2] add book");
            choise = readUserInt();
            switch (choise) {
                case 0:
                    run = false;
                    break;
                
                case 1:
                    removeBook(recommendation);
                    break;

                case 2:
                    addBook(recommendation);
                    break;
                default:
                    break;
            }
        }
        endPrint();
    }

    private static void addBook(Recommendation recommendation) {
        midPrint("[" + recommendation.getTargetAudience() + "] add book");
        midPrint("[" + recommendation.getTargetAudience() + "] set book author:\n");
        String author = readUserString();
        midPrint("[" + recommendation.getTargetAudience() + "] set book title:\n");
        String title = readUserString();
        midPrint("[" + recommendation.getTargetAudience() + "] set book genre:\n");
        String genre = readUserString();
        midPrint("[" + recommendation.getTargetAudience() + "] new book " + title + " added");
        recommendation.addBook(new Book(author, title, genre));
    }

    private static void removeBook(Recommendation recommendation) {
        midPrint("[" + recommendation.getTargetAudience() + "] select a book to remove");
        ArrayList<Book> recommendationBooks = recommendation.getBooks();
        for(int i = 0; i < recommendationBooks.size(); i++) {
            midPrint("[" + recommendation.getTargetAudience() + "] [" + i + "] " + recommendationBooks.get(i));
        }
        int choise = readUserInt();
        midPrint("[" + recommendation.getTargetAudience() + "] book " + choise + " removed");
        recommendation.removeBook(recommendation.getBook(choise));
    }

    private static String readUserString() {
        return scanner.next();
    }

    private static int readUserInt() {
        return scanner.nextInt();
    }
}
