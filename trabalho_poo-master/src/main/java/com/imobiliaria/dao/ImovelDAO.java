package com.imobiliaria.dao;

import com.imobiliaria.model.Imovel;
import com.imobiliaria.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImovelDAO {

    public void create(Imovel imovel) {
        String sql = "INSERT INTO Imovel(endereco, tipo, quartos, banheiros, area, valorAluguelSugerido, disponivel) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, imovel.getEndereco());
            pstmt.setString(2, imovel.getTipo());
            pstmt.setInt(3, imovel.getQuartos());
            pstmt.setInt(4, imovel.getBanheiros());
            pstmt.setDouble(5, imovel.getArea());
            pstmt.setDouble(6, imovel.getValorAluguelSugerido());
            pstmt.setBoolean(7, imovel.isDisponivel());
            pstmt.executeUpdate();
            System.out.println("Imóvel adicionado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao adicionar imóvel: " + e.getMessage());
        }
    }

    public List<Imovel> readAll() {
        List<Imovel> imoveis = new ArrayList<>();
        String sql = "SELECT * FROM Imovel";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Imovel imovel = new Imovel(
                    rs.getInt("id"),
                    rs.getString("endereco"),
                    rs.getString("tipo"),
                    rs.getInt("quartos"),
                    rs.getInt("banheiros"),
                    rs.getDouble("area"),
                    rs.getDouble("valorAluguelSugerido"),
                    rs.getBoolean("disponivel")
                );
                imoveis.add(imovel);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar imóveis: " + e.getMessage());
        }
        return imoveis;
    }

    public List<Imovel> readAvailable() {
        List<Imovel> imoveis = new ArrayList<>();
        String sql = "SELECT * FROM Imovel WHERE disponivel = TRUE";
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Imovel imovel = new Imovel(
                    rs.getInt("id"),
                    rs.getString("endereco"),
                    rs.getString("tipo"),
                    rs.getInt("quartos"),
                    rs.getInt("banheiros"),
                    rs.getDouble("area"),
                    rs.getDouble("valorAluguelSugerido"),
                    rs.getBoolean("disponivel")
                );
                imoveis.add(imovel);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar imóveis disponíveis: " + e.getMessage());
        }
        return imoveis;
    }

    public void update(Imovel imovel) {
        String sql = "UPDATE Imovel SET endereco = ?, tipo = ?, quartos = ?, banheiros = ?, area = ?, valorAluguelSugerido = ?, disponivel = ? WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, imovel.getEndereco());
            pstmt.setString(2, imovel.getTipo());
            pstmt.setInt(3, imovel.getQuartos());
            pstmt.setInt(4, imovel.getBanheiros());
            pstmt.setDouble(5, imovel.getArea());
            pstmt.setDouble(6, imovel.getValorAluguelSugerido());
            pstmt.setBoolean(7, imovel.isDisponivel());
            pstmt.setInt(8, imovel.getId());
            pstmt.executeUpdate();
            System.out.println("Imóvel atualizado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar imóvel: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM Imovel WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Imóvel excluído com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir imóvel: " + e.getMessage());
        }
    }
}


