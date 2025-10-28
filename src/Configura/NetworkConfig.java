/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Configura;

/**
 *
 * @author O26313
 */
public enum NetworkConfig {
    INSTANCE; // única instancia garantizada por el enum

    private String serverIp = "8.8.8.8";
    private int port = 8080;

    public String getServerIp() {
        return serverIp;
    }

    public int getPort() {
        return port;
    }

    public void connect() {
        System.out.println("Conectando al servidor " + serverIp + ":" + port);
    }
}
