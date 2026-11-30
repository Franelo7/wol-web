package com.franelo.wol;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class WolSender {
    private static final int PORT = 9;
    private static final int MAC_BYTES = 6;
    private static final int HEADER_BYTES = 6;
    private static final int MAC_REPETITIONS = 16;

    static byte[] parseMac(String mac) {
        byte[] macBytes = new byte[MAC_BYTES];
        // Correct MAC 1
        if (mac == null)
            throw new IllegalArgumentException();

        mac = mac.trim();
        String[] parts = mac.split("[:-]");

        // Correct MAC2
        if (parts.length != MAC_BYTES) {
            throw new IllegalArgumentException();
        }
        // Conversion to hexadecimal
        for (int i = 0; i < parts.length; i++) {
            if (parts[i].length() != 2) {
                throw new IllegalArgumentException();
            }
            macBytes[i] = (byte) Integer.parseInt(parts[i], 16);

        }
        return macBytes;
    }

    static public byte[] buildPacket(byte[] macBytes) {
        byte[] packet = new byte[HEADER_BYTES + MAC_REPETITIONS * MAC_BYTES];
        // Synchronization stream
        for (int i = 0; i < HEADER_BYTES; i++) {
            packet[i] = (byte) 0xFF;
        }
        // MAC repeated 16 times
        for (int i = HEADER_BYTES; i < packet.length; i += MAC_BYTES) {
            System.arraycopy(macBytes, 0, packet, i, macBytes.length);
        }
        return packet;
    }

    public static void send(String mac, String broadcastIp) throws Exception {
        byte[] macBytes = parseMac(mac);
        byte[] magicPacket = buildPacket(macBytes);
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setBroadcast(true);
            DatagramPacket packet = new DatagramPacket(magicPacket, magicPacket.length,
                    InetAddress.getByName(broadcastIp), PORT);
            socket.send(packet);
        }

    }
}
