package br.edu.utfpr.redes;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Cliente {
    private static Socket conexao;
    private static DataInputStream entrada;
    private static DataOutputStream saida;

    public static void main(String[] args) {

        try {
            //conectar ao servidor
            conexao = new Socket("127.0.0.1", 55000);
            //enviar um numero inteiro
            saida = new DataOutputStream(conexao.getOutputStream());
            int numero = 10;
            saida.writeInt(numero);
            //receber resposta do servidor
            entrada = new DataInputStream(conexao.getInputStream());
            String resposta = entrada.readUTF();
            System.out.println("Resposta do servidor: " + resposta);
            //fechar conexao
            conexao.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
