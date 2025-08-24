package com.imobiliaria.service;

import com.imobiliaria.dao.ClienteDAO;
import com.imobiliaria.model.Cliente;

import java.util.List;

public class ClienteService {
    private ClienteDAO clienteDAO;

    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }

    public void cadastrarCliente(Cliente cliente) {
        clienteDAO.create(cliente);
    }

    public List<Cliente> listarTodosClientes() {
        return clienteDAO.readAll();
    }

    public Cliente buscarClientePorId(int id) {
        return clienteDAO.findById(id);
    }

    public void atualizarCliente(Cliente cliente) {
        clienteDAO.update(cliente);
    }

    public void excluirCliente(int id) {
        clienteDAO.delete(id);
    }
}


