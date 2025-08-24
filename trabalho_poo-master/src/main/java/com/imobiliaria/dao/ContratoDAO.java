package com.imobiliaria.dao;

import com.imobiliaria.model.Contrato;
import com.imobiliaria.util.DatabaseUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {

    public void create(Contrato contrato) {
        String sql = "INSERT INTO Contrato(idImovel, idCliente, dataInicio, dataFim, valorAluguel, ativo) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contrato.getIdImovel());
            pstmt.setInt(2, contrato.getIdCliente());
            pstmt.setString(3, contrato.getDataInicio());
            pstmt.setString(4, contrato.getDataFim());
            pstmt.setDouble(5, contrato.getValorAluguel());
            pstmt.setBoolean(6, contrato.isAtivo());
            pstmt.executeUpdate();
            System.out.println("Contrato adicionado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao adicionar contrato: " + e.getMessage());
        }
    }

    public List<Contrato> readAll() {
        List<Contrato> contratos = new ArrayList<>();
        String sql = "SELECT * FROM Contrato";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Contrato contrato = new Contrato(
                    rs.getInt("id"),
                    rs.getInt("idImovel"),
                    rs.getInt("idCliente"),
                    rs.getString("dataInicio"),
                    rs.getString("dataFim"),
                    rs.getDouble("valorAluguel"),
                    rs.getBoolean("ativo")
                );
                contratos.add(contrato);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos: " + e.getMessage());
        }
        return contratos;
    }

    public List<Contrato> readActive() {
        List<Contrato> contratos = new ArrayList<>();
        String sql = "SELECT * FROM Contrato WHERE ativo = TRUE";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Contrato contrato = new Contrato(
                    rs.getInt("id"),
                    rs.getInt("idImovel"),
                    rs.getInt("idCliente"),
                    rs.getString("dataInicio"),
                    rs.getString("dataFim"),
                    rs.getDouble("valorAluguel"),
                    rs.getBoolean("ativo")
                );
                contratos.add(contrato);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos ativos: " + e.getMessage());
        }
        return contratos;
    }

    public List<Contrato> readExpiringIn30Days() {
        List<Contrato> contratos = new ArrayList<>();
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);
        String sql = "SELECT * FROM Contrato WHERE ativo = TRUE AND dataFim BETWEEN ? AND ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, today.toString());
            pstmt.setString(2, thirtyDaysLater.toString());
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Contrato contrato = new Contrato(
                    rs.getInt("id"),
                    rs.getInt("idImovel"),
                    rs.getInt("idCliente"),
                    rs.getString("dataInicio"),
                    rs.getString("dataFim"),
                    rs.getDouble("valorAluguel"),
                    rs.getBoolean("ativo")
                );
                contratos.add(contrato);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos expirando em 30 dias: " + e.getMessage());
        }
        return contratos;
    }

    public void update(Contrato contrato) {
        String sql = "UPDATE Contrato SET idImovel = ?, idCliente = ?, dataInicio = ?, dataFim = ?, valorAluguel = ?, ativo = ? WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contrato.getIdImovel());
            pstmt.setInt(2, contrato.getIdCliente());
            pstmt.setString(3, contrato.getDataInicio());
            pstmt.setString(4, contrato.getDataFim());
            pstmt.setDouble(5, contrato.getValorAluguel());
            pstmt.setBoolean(6, contrato.isAtivo());
            pstmt.setInt(7, contrato.getId());
            pstmt.executeUpdate();
            System.out.println("Contrato atualizado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar contrato: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Contrato WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Contrato excluído com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir contrato: " + e.getMessage());
        }
    }
}


