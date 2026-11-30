package com.franelo.wol;

import io.javalin.Javalin;

public class App {
    public static void main(String[] args) {
        Javalin.create(config -> {
            config.routes.post("/wake", ctx -> {
                try {
                    WolSender.send("CC-28-AA-38-AF-6D", "192.168.1.255");
                    ctx.status(200);
                    ctx.result("WOL packet sent");
                } catch (Exception e) {
                    ctx.status(500);
                    ctx.result("Error sending WOL: \n" + e.getMessage());
                }
            });

        }).start(7070);
    }
}