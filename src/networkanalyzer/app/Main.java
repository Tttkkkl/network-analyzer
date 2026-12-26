package networkanalyzer.app;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import networkanalyzer.analysis.NetworkAnalyzer;
import networkanalyzer.core.Network;
import networkanalyzer.data.NetworkFile;
import networkanalyzer.data.NetworkGenerator;
import networkanalyzer.model.Device;


public class Main {
    private static final String FILE = "data/network.txt";
    private static final Scanner scanner = new Scanner(System.in);
    private static Network  network;
    private static NetworkAnalyzer analyzer;

    public static void main (String[] args){
        if (!new File (FILE).exists()){
            new File("data").mkdir();
            NetworkFile.save(NetworkGenerator.generate(40, 80, 42), FILE);
        }
        network = NetworkFile.load(FILE);
        analyzer = new NetworkAnalyzer(network);

        String choice = "";
        while (!choice.equals("0")){
            printMenu();
            choice = ask("choice");
            try {
                run(choice);
            }catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }


        }
    }
    private static void printMenu(){
        System.out.println();
        System.out.println("1. List devices");
        System.out.println("2. Find shortest path");
        System.out.println("0. Exit");
    }
    private static void run(String choice){
        switch (choice){
            case "1" -> listDevices();
            case "2" -> findPath();
            case"0" -> System.out.println("Bye !");
            default -> System.out.println("Unknown choice");
        }
    }
    private static String ask(String question){
        System.out.println(question + ":");
        return scanner.nextLine().trim();
    }
    private static void listDevices(){
        for (Device d : network.getDevices()){
            System.out.println(d);
        }
    }
    private static void findPath(){
        String from = ask("From");
        String to = ask("To");
        ArrayList<String> path = analyzer.shortestPath(from, to);
        if (path.isEmpty()){
            System.out.println("No path Found");
        }else {
            System.out.println(String.join("->", path));
            System.out.println("Steps " + (path.size()- 1));
        }
    }
}
