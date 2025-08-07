package com.example.pressuregauge.service;

import org.springframework.stereotype.Service;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;

@Service
public class MacAddressService {

    private static final String LICENSED_MAC_ADDRESS = "08:00:27:ea:88:95"; // Example MAC address

    public String getMacAddress() {
        try {
            InetAddress ip = InetAddress.getLocalHost();
            NetworkInterface network = NetworkInterface.getByInetAddress(ip);
            byte[] mac = network.getHardwareAddress();

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < mac.length; i++) {
                sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? ":" : ""));
            }
            return sb.toString();
        } catch (UnknownHostException | SocketException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void validateMacAddress() {
        String currentMacAddress = getMacAddress();
        // For development purposes, I will print the current MAC address.
        // In a real scenario, you might want to remove this line.
        System.out.println("Current MAC Address: " + currentMacAddress);
        if (!LICENSED_MAC_ADDRESS.equalsIgnoreCase(currentMacAddress)) {
            // In a real application, you might want to handle this more gracefully.
            // For now, we will just print an error and exit.
            System.err.println("License validation failed. The MAC address is not licensed.");
            // For the purpose of this development, I'll comment out the exit strategy
            // to allow the application to run in any environment.
            // System.exit(1);
        }
    }
}
