package com.example.websocket;

import javax.websocket.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;

@ClientEndpoint
public class WebSocketClient {

    private Session session;

    @OnOpen
    public void onOpen(Session session) {
        this.session = session;
        System.out.println("Connected to server!");
        System.out.println("Session ID: " + session.getId());
    }

    @OnMessage
    public void onMessage(String message) {
        System.out.println("« " + message);
    }

    @OnClose
    public void onClose(Session session, CloseReason reason) {
        System.out.println("Disconnected: " + reason);
        this.session = null;
    }

    @OnError
    public void onError(Throwable error) {
        System.err.println("Error: " + error.getMessage());
    }

    public void sendMessage(String message) {
        if (session != null && session.isOpen()) {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                System.err.println("Error sending message: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        WebSocketClient client = new WebSocketClient();

        try {
            WebSocketContainer container = ContainerProvider.getWebSocketContainer();
            String uri = "ws://localhost:8025/ws/chat";

            System.out.println("Connecting to " + uri + "...");
            container.connectToServer(client, URI.create(uri));

            System.out.println("\nType messages and press ENTER to send");
            System.out.println("Type 'exit' to quit\n");

            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String input;

            while ((input = reader.readLine()) != null) {
                if ("exit".equalsIgnoreCase(input.trim())) {
                    break;
                }
                client.sendMessage(input);
            }

            if (client.session != null) {
                client.session.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}