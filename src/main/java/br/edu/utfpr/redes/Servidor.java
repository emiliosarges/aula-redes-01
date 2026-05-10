package br.edu.utfpr.redes;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    private static ServerSocket servidor;
    private static Socket conexao;
    private static DataInputStream entrada;
    private static DataOutputStream saida;


    public static void main(String[] args) {

        try {
            //especificar uma prota e aguardar conexao
            servidor = new ServerSocket(55000);
            conexao = servidor.accept();

            //receber dados cliente
            int valor;
            entrada = new DataInputStream(conexao.getInputStream());
            valor = entrada.readInt();

            //realizar a verificacao do valor
            String resultado = "";
            resultado = (valor > 0)
                    ? "O valor é Maior que zero"
                    : "O valor é menor ou igual a zero";

            //retornar dados ao cliente
            saida = new DataOutputStream(conexao.getOutputStream());
            saida.writeUTF(resultado);

            //fechar a conexao
            conexao.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
