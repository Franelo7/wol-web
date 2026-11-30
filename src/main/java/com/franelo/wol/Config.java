package com.franelo.wol;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

class Config {
    public final int port;
    public final String user;
    public final String pass;
    public final String mac;
    public final String broadcast;
    public final int wolPort;

    public Config(Path path) throws IOException {
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            props.load(in);
        }
        this.port = Integer.parseInt(props.getProperty("port", "7070").trim());
        this.user = props.getProperty("user", "").trim();
        this.pass = props.getProperty("pass", "").trim();
        this.mac = props.getProperty("mac", "").trim();
        this.broadcast = props.getProperty("broadcast", "").trim();
        this.wolPort = Integer.parseInt(props.getProperty("wolPort", "9").trim());
    }
}
