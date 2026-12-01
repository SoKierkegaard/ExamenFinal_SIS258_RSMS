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

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author LAB205-10
 */
public class ServidorArco {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/db_biblioteca";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    static Connection abrirConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    public static void main(String[] args) throws IOException, SQLException {
        ServerSocket servidor = new ServerSocket(5002);
        Socket cliente = servidor.accept();
        atender(cliente);
        servidor.close();
    }

    static void atender(Socket s) throws IOException, SQLException {
        s.setSoTimeout(3000);
        var in = new BufferedReader(new InputStreamReader(
                s.getInputStream(), StandardCharsets.UTF_8));
        var out = new PrintWriter(new OutputStreamWriter(
                s.getOutputStream(), StandardCharsets.UTF_8), true);
        String linea = in.readLine();
        String[] partes = linea.split("|", -1);
        String entrada = partes[0];
        String codigoEjemplar = partes[1];
        String RU = partes[2];
        
        if(entrada=="SALIDA"){
            Boolean operacionEjemplar=verificarCodigo(codigoEjemplar);
            Boolean operacionRU=verificarRU(RU);
            if(operacionEjemplar && operacionRU){
                out.println("PERMITIDO");
            }else{
                out.println("ALERTA");
            }
        }else{
            out.println("No es una operacion valida");
        }
        
    }

    static Boolean verificarCodigo(String codigoEjemplar) throws SQLException {
        String sql = "SELECT codigoEjemplar FROM libros WHERE codigoEjemplar=? ";
        try ( Connection conexion = abrirConexion();  var consulta = conexion.prepareStatement(sql)) {
            consulta.setString(2, codigoEjemplar);
            try(var filas= consulta.executeQuery()){
                String nombre=filas.getString("codigoEjemplar");
                return nombre!=null;
            }
        }
    }
    
    static Boolean verificarRU(String RU) throws SQLException {
        String sql = "SELECT RU FROM prestamos WHERE RU=? ";
        try ( Connection conexion = abrirConexion();  var consulta = conexion.prepareStatement(sql)) {
            consulta.setString(2, RU);
            try(var filas= consulta.executeQuery()){
                String nombre=filas.getString("RU");
                return nombre!=null;
            }
        }
    }
}
