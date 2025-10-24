package com.sayf;
import java.io.*;
import com.sayf.model.Voiture;
import java.net.*;
import java.util.ArrayList;
import java.util.List;

public class ServerTCP {

    private static List<Voiture> parc = new ArrayList<>();

    public static void main(String[] args) {
        int port = 1234;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur démarré sur le port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connecté : " + socket.getInetAddress());

                new Thread(new ClientHandler(socket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                    ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                    ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())
            ) {
                Object request;
                while ((request = ois.readObject()) != null) {
                    if (request instanceof String) {
                        String command = (String) request;
                        switch (command.toLowerCase()) {
                            case "consulter":
                                oos.writeObject(parc);
                                oos.flush();
                                break;
                            default:
                                oos.writeObject("Commande inconnue !");
                                oos.flush();
                        }
                    } else if (request instanceof Voiture) {
                        Voiture v = (Voiture) request;
                        parc.add(v);
                        oos.writeObject("Voiture ajoutée avec succès !");
                        oos.flush();
                    } else if (request instanceof Object[]) {
                        Object[] arr = (Object[]) request;
                        if (arr[0].equals("remplir")) {
                            int index = (Integer) arr[1];
                            double quantite = (Double) arr[2];
                            if (index >= 0 && index < parc.size()) {
                                parc.get(index).setCarburant(parc.get(index).getCarburant() + quantite);
                                oos.writeObject("Carburant ajouté !");
                            } else {
                                oos.writeObject("Index invalide !");
                            }
                            oos.flush();
                        }
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Client déconnecté.");
            }
        }
    }
}
