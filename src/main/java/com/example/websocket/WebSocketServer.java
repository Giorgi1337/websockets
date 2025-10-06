package com.example.websocket;

import org.glassfish.tyrus.server.Server;

public class WebSocketServer {

    public static void main(String[] args) {
        Server server = new Server("localhost", 8025, "/ws", null, WebSocketEndpoint.class);

        try {
            server.start();
            System.out.println("========================================");
            System.out.println("WebSocket Server Started!");
            System.out.println("URL: ws://localhost:8025/ws/chat");
            System.out.println("========================================");

            Thread.currentThread().join();

        } catch (InterruptedException e) {
            System.out.println("\nShutting down...");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            server.stop();
            System.out.println("Server stopped");
        }
    }
}