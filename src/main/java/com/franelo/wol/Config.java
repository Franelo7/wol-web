package com.franelo.wol;

class Config {
    String mac;
    String broadcast;
    int port;

    Config(String mac, String broadcast, int port) {
        this.mac = mac;
        this.broadcast = broadcast;
        this.port = port;
    }
}
