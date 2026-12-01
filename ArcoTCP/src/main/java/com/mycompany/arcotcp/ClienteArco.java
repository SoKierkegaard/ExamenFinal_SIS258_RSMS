/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arcotcp;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 *
 * @author LAB205-10
 */
public class ClienteArco {
    public static void main(String[] args) throws IOException {
        BufferedReader consola = new BufferedReader(
                new InputStreamReader(System.in));
        System.out.println("Ingresa el libro: ");
        String mensaje = consola.readLine();
        try (Socket s = new Socket()) {
            s.connect(new InetSocketAddress("localhost", 5002), 3000);
            s.setSoTimeout(3000);
            var in = new BufferedReader(new InputStreamReader(
                    s.getInputStream(), StandardCharsets.UTF_8));
            var out = new PrintWriter(new OutputStreamWriter(
                    s.getOutputStream(), StandardCharsets.UTF_8), true);

            out.println(mensaje);

            String respuesta = in.readLine();
            if (respuesta == null) {
                throw new EOFException("Sin respuesta");
            }
            System.out.println(respuesta);
        }
    }
}
