package com.sayf;
import com.sayf.model.Voiture;

import java.io.*;
import java.net.*;
import java.util.List;
import java.util.Scanner;

public class ClientTCP {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
             Scanner scanner = new Scanner(System.in)) {

            while (true) {
                System.out.println("1- Ajouter voiture");
                System.out.println("2- Consulter parc");
                System.out.println("3- Remplir carburant");
                System.out.println("4- Quitter");
                System.out.print("Choix: ");
                int choix = scanner.nextInt();
                scanner.nextLine();

                switch (choix) {
                    case 1:
                        System.out.print("Marque: ");
                        String marque = scanner.nextLine();
                        System.out.print("Modèle: ");
                        String modele = scanner.nextLine();
                        System.out.print("Année: ");
                        int annee = scanner.nextInt();
                        System.out.print("Carburant (L): ");
                        double carburant = scanner.nextDouble();
                        scanner.nextLine();

                        Voiture v = new Voiture(marque, modele, annee, carburant);
                        oos.writeObject(v);
                        oos.flush();

                        System.out.println(ois.readObject());
                        break;

                    case 2:
                        oos.writeObject("consulter");
                        oos.flush();

                        List<Voiture> parc = (List<Voiture>) ois.readObject();
                        parc.forEach(System.out::println);
                        break;

                    case 3:
                        System.out.print("Index voiture: ");
                        int index = scanner.nextInt();
                        System.out.print("Quantité à ajouter: ");
                        double quantite = scanner.nextDouble();
                        scanner.nextLine();

                        Object[] request = new Object[] {"remplir", index, quantite};
                        oos.writeObject(request);
                        oos.flush();

                        System.out.println(ois.readObject());
                        break;

                    case 4:
                        System.out.println("Au revoir !");
                        return;

                    default:
                        System.out.println("Choix invalide !");
                }
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
