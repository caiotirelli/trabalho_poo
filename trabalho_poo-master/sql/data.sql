INSERT INTO Imovel (endereco, tipo, quartos, banheiros, area, valorAluguelSugerido, disponivel) VALUES
('Rua A, 123, Centro, Cidade', 'Apartamento', 2, 1, 75.5, 1500.00, TRUE),
('Av. B, 456, Bairro X, Cidade', 'Casa', 3, 2, 120.0, 2500.00, TRUE),
('Travessa C, 789, Bairro Y, Cidade', 'Apartamento', 1, 1, 45.0, 1000.00, FALSE),
('Rua D, 101, Centro, Cidade', 'Casa', 4, 3, 200.0, 4000.00, TRUE);

INSERT INTO Cliente (nome, cpf, telefone, email) VALUES
('João Silva', '111.111.111-11', '9999-1111', 'joao.silva@email.com'),
('Maria Souza', '222.222.222-22', '8888-2222', 'maria.souza@email.com'),
('Pedro Santos', '333.333.333-33', '7777-3333', 'pedro.santos@email.com');

INSERT INTO Contrato (idImovel, idCliente, dataInicio, dataFim, valorAluguel, ativo) VALUES
(1, 1, '2024-01-01', '2025-01-01', 1500.00, TRUE),
(2, 2, '2024-03-15', '2025-03-15', 2500.00, TRUE),
(3, 1, '2023-11-01', '2024-11-01', 1000.00, FALSE),
(4, 3, '2024-07-01', '2025-07-01', 4000.00, TRUE),
(1, 3, '2024-08-01', '2024-09-01', 1500.00, TRUE);


