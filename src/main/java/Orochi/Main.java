package Orochi;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import Orochi.api.MenuChoice;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        MenuChoice menu = new MenuChoice();
        System.out.println("Choose an option:");
        System.out.println("1. Now Playing Movies");
        System.out.println("2. Popular Movies");
        System.out.println("3. Top Rated Movies");
        System.out.println("4. Upcoming Movies");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.println(menu.nowPlaying());
                break;
            case 2:
                System.out.println(menu.popular());
                break;
            case 3:
                System.out.println(menu.topRated());
                break;
            case 4:
                System.out.println(menu.upcoming());
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}



