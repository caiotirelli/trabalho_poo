package com.imobiliaria.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtil {

    private static final String URL = "jdbc:sqlite:imobiliaria.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void createTables() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Tabela Imovel
            String createImovelTable = "CREATE TABLE IF NOT EXISTS Imovel (\n" +
                                       "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                                       "    endereco TEXT NOT NULL,\n" +
                                       "    tipo TEXT NOT NULL,\n" +
                                       "    quartos INTEGER,\n" +
                                       "    banheiros INTEGER,\n" +
                                       "    area REAL,\n" +
                                       "    valorAluguelSugerido REAL,\n" +
                                       "    disponivel BOOLEAN NOT NULL\n" +
                                       ");";
            stmt.execute(createImovelTable);

            // Tabela Cliente
            String createClienteTable = "CREATE TABLE IF NOT EXISTS Cliente (\n" +
                                        "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                                        "    nome TEXT NOT NULL,\n" +
                                        "    cpf TEXT NOT NULL UNIQUE,\n" +
                                        "    telefone TEXT,\n" +
                                        "    email TEXT\n" +
                                        ");";
            stmt.execute(createClienteTable);

            // Tabela Contrato
            String createContratoTable = "CREATE TABLE IF NOT EXISTS Contrato (\n" +
                                         "    id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                                         "    idImovel INTEGER NOT NULL,\n" +
                                         "    idCliente INTEGER NOT NULL,\n" +
                                         "    dataInicio TEXT NOT NULL,\n" +
                                         "    dataFim TEXT NOT NULL,\n" +
                                         "    valorAluguel REAL NOT NULL,\n" +
                                         "    ativo BOOLEAN NOT NULL,\n" +
                                         "    FOREIGN KEY (idImovel) REFERENCES Imovel(id),\n" +
                                         "    FOREIGN KEY (idCliente) REFERENCES Cliente(id)\n" +
                                         ");";
            stmt.execute(createContratoTable);

            System.out.println("Tabelas criadas ou já existentes.");

        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }
}


