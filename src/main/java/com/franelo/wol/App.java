package com.franelo.wol;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import io.javalin.Javalin;

public class App {
    public static void main(String[] args) {
        Config configData;
        try {
            configData = loadConfig("config.properties");
        } catch (Exception e) {
            System.err.println("Config error: " + e.getMessage());
            return;
        }

        Javalin.create(config -> {
            config.routes.post("/wake", ctx -> {
                try {
                    WolSender.send(configData.mac, configData.broadcast);
                    ctx.status(200);
                    ctx.result("WOL packet sent");
                } catch (Exception e) {
                    ctx.status(500);
                    ctx.result("Error sending WOL: " + e.getMessage());
                }
            });
        }).start(configData.port);
    }

    private static Config loadConfig(String filePath) throws IOException {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            props.load(fis);
        }

        String mac = props.getProperty("mac");
        String broadcast = props.getProperty("broadcast");
        String portStr = props.getProperty("port");

        if (mac == null || mac.isBlank() || broadcast == null || broadcast.isBlank() || portStr == null
                || portStr.isBlank()) {
            throw new IllegalArgumentException("Missing required properties: mac, broadcast, port");
        }

        int port = Integer.parseInt(portStr.trim());
        return new Config(mac.trim(), broadcast.trim(), port);
    }
}