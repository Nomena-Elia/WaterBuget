package main;

import utils.State;
import algo.Solver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class Main {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (!Thread.currentThread().isInterrupted()) {
                try (Socket socket = serverSocket.accept();
                        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                        PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                    System.out.println("HAHA : " + socket.getRemoteSocketAddress());
                    String line = in.readLine();
                    if (line != null && !line.isBlank()) {
                        String[] parts = line.trim().split(",");
                        int capa = Integer.parseInt(parts[0]);
                        int capb = Integer.parseInt(parts[1]);
                        int target = Integer.parseInt(parts[2]);
                        Solver solver = new Solver(target, new int[] { capa, capb });
                        List<State> path = solver.solve();
                        if (path != null) {
                            for (State state : path) {
                                out.println(state.a() + "," + state.b());
                                Thread.sleep(100);
                            }
                        }
                        out.println("END");
                        System.out.println("Mety.");
                    }
                } catch (Exception e) {
                    System.err.println("Tsy mety: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}