package com.imobiliaria.service;

import com.imobiliaria.dao.ImovelDAO;
import com.imobiliaria.model.Imovel;

import java.util.List;

public class ImovelService {
    private ImovelDAO imovelDAO;

    public ImovelService() {
        this.imovelDAO = new ImovelDAO();
    }

    public void cadastrarImovel(Imovel imovel) {
        imovelDAO.create(imovel);
    }

    public List<Imovel> listarImoveisDisponiveis() {
        return imovelDAO.readAvailable();
    }

    public List<Imovel> listarTodosImoveis() {
        return imovelDAO.readAll();
    }

    public void atualizarImovel(Imovel imovel) {
        imovelDAO.update(imovel);
    }

    public void excluirImovel(int id) {
        imovelDAO.delete(id);
    }
}


