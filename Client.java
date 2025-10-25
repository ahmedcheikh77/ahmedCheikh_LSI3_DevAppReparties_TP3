package tp3DAR.ACTIVITE_A;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 1234;
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
           
            // Lire le message de bienvenue du serveur
            String serverResponse = in.readLine();
            System.out.println(serverResponse);
           
            System.out.println("Connecté au serveur " + SERVER_HOST + ":" + SERVER_PORT);
            System.out.println("Tapez vos messages (tapez 'quit' pour quitter):");
           
            // Thread pour lire les messages du serveur
            Thread readerThread = new Thread(() -> {
                try {
                    String response;
                    while ((response = in.readLine()) != null) {
                        System.out.println(response);
                    }
                } catch (IOException e) {
                    System.out.println("Connexion au serveur perdue.");
                }
            });
            readerThread.start();
           
            // Envoyer les messages au serveur
            String userInput;
            while (true) {
                userInput = scanner.nextLine();
                out.println(userInput);
               
                if (userInput.equalsIgnoreCase("quit")) {
                    break;
                }
            }
           
            scanner.close();
            System.out.println("Déconnexion...");
           
        } catch (UnknownHostException e) {
            System.err.println("Hôte inconnu: " + SERVER_HOST);
        } catch (IOException e) {
            System.err.println("Erreur de connexion: " + e.getMessage());
        }
    }
}
