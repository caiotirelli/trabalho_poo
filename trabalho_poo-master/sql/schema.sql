CREATE TABLE IF NOT EXISTS Imovel (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    endereco TEXT NOT NULL,
    tipo TEXT NOT NULL,
    quartos INTEGER,
    banheiros INTEGER,
    area REAL,
    valorAluguelSugerido REAL,
    disponivel BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS Cliente (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    cpf TEXT NOT NULL UNIQUE,
    telefone TEXT,
    email TEXT
);

CREATE TABLE IF NOT EXISTS Contrato (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    idImovel INTEGER NOT NULL,
    idCliente INTEGER NOT NULL,
    dataInicio TEXT NOT NULL,
    dataFim TEXT NOT NULL,
    valorAluguel REAL NOT NULL,
    ativo BOOLEAN NOT NULL,
    FOREIGN KEY (idImovel) REFERENCES Imovel(id),
    FOREIGN KEY (idCliente) REFERENCES Cliente(id)
);


