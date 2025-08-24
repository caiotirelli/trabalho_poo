package com.imobiliaria.service;

import com.imobiliaria.dao.ContratoDAO;
import com.imobiliaria.model.Contrato;

import java.util.List;

public class ContratoService {
    private ContratoDAO contratoDAO;

    public ContratoService() {
        this.contratoDAO = new ContratoDAO();
    }

    public void cadastrarContrato(Contrato contrato) {
        contratoDAO.create(contrato);
    }

    public List<Contrato> listarContratosAtivos() {
        return contratoDAO.readActive();
    }

    public List<Contrato> listarContratosExpirandoEm30Dias() {
        return contratoDAO.readExpiringIn30Days();
    }

    public List<Contrato> listarTodosContratos() {
        return contratoDAO.readAll();
    }

    public void atualizarContrato(Contrato contrato) {
        contratoDAO.update(contrato);
    }

    public void excluirContrato(int id) {
        contratoDAO.delete(id);
    }
}


