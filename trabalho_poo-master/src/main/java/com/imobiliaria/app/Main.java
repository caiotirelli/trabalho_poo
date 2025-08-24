package com.imobiliaria.app;

import com.imobiliaria.model.Cliente;
import com.imobiliaria.model.Contrato;
import com.imobiliaria.model.Imovel;
import com.imobiliaria.service.ClienteService;
import com.imobiliaria.service.ContratoService;
import com.imobiliaria.service.ImovelService;
import com.imobiliaria.util.DatabaseUtil;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ImovelService imovelService = new ImovelService();
    private static ClienteService clienteService = new ClienteService();
    private static ContratoService contratoService = new ContratoService();

    public static void main(String[] args) {
        DatabaseUtil.createTables();
        exibirMenuPrincipal();
    }

    private static void exibirMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n--- Sistema de Gestão Imobiliária ---");
            System.out.println("1. Gestão de Imóveis");
            System.out.println("2. Gestão de Clientes");
            System.out.println("3. Gestão de Contratos");
            System.out.println("4. Relatórios");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    menuImoveis();
                    break;
                case 2:
                    menuClientes();
                    break;
                case 3:
                    menuContratos();
                    break;
                case 4:
                    menuRelatorios();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }

    private static void menuImoveis() {
        int opcao;
        do {
            System.out.println("\n--- Gestão de Imóveis ---");
            System.out.println("1. Cadastrar Imóvel");
            System.out.println("2. Listar Todos os Imóveis");
            System.out.println("3. Listar Imóveis Disponíveis");
            System.out.println("4. Atualizar Imóvel");
            System.out.println("5. Excluir Imóvel");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarImovel();
                    break;
                case 2:
                    listarTodosImoveis();
                    break;
                case 3:
                    listarImoveisDisponiveis();
                    break;
                case 4:
                    atualizarImovel();
                    break;
                case 5:
                    excluirImovel();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarImovel() {
        System.out.println("\n--- Cadastrar Imóvel ---");
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Tipo (Casa, Apartamento, etc.): ");
        String tipo = scanner.nextLine();
        System.out.print("Número de quartos: ");
        int quartos = lerInteiro();
        System.out.print("Número de banheiros: ");
        int banheiros = lerInteiro();
        System.out.print("Área (m²): ");
        double area = lerDouble();
        System.out.print("Valor de Aluguel Sugerido: ");
        double valorAluguelSugerido = lerDouble();
        System.out.print("Disponível para aluguel (true/false): ");
        boolean disponivel = lerBoolean();

        Imovel imovel = new Imovel(endereco, tipo, quartos, banheiros, area, valorAluguelSugerido, disponivel);
        imovelService.cadastrarImovel(imovel);
    }

    private static void listarTodosImoveis() {
        System.out.println("\n--- Todos os Imóveis ---");
        List<Imovel> imoveis = imovelService.listarTodosImoveis();
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado.");
        } else {
            imoveis.forEach(System.out::println);
        }
    }

    private static void listarImoveisDisponiveis() {
        System.out.println("\n--- Imóveis Disponíveis para Aluguel ---");
        List<Imovel> imoveis = imovelService.listarImoveisDisponiveis();
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel disponível para aluguel.");
        } else {
            imoveis.forEach(System.out::println);
        }
    }

    private static void atualizarImovel() {
        System.out.println("\n--- Atualizar Imóvel ---");
        System.out.print("ID do imóvel a ser atualizado: ");
        int id = lerInteiro();
        scanner.nextLine(); // Consumir a nova linha

        // Poderíamos buscar o imóvel pelo ID para preencher os campos, mas para simplificar, pediremos todos novamente.
        System.out.print("Novo Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Novo Tipo (Casa, Apartamento, etc.): ");
        String tipo = scanner.nextLine();
        System.out.print("Novo Número de quartos: ");
        int quartos = lerInteiro();
        System.out.print("Novo Número de banheiros: ");
        int banheiros = lerInteiro();
        System.out.print("Nova Área (m²): ");
        double area = lerDouble();
        System.out.print("Novo Valor de Aluguel Sugerido: ");
        double valorAluguelSugerido = lerDouble();
        System.out.print("Novo status de Disponibilidade (true/false): ");
        boolean disponivel = lerBoolean();

        Imovel imovel = new Imovel(id, endereco, tipo, quartos, banheiros, area, valorAluguelSugerido, disponivel);
        imovelService.atualizarImovel(imovel);
    }

    private static void excluirImovel() {
        System.out.println("\n--- Excluir Imóvel ---");
        System.out.print("ID do imóvel a ser excluído: ");
        int id = lerInteiro();
        imovelService.excluirImovel(id);
    }

    private static void menuClientes() {
        int opcao;
        do {
            System.out.println("\n--- Gestão de Clientes ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Todos os Clientes");
            System.out.println("3. Atualizar Cliente");
            System.out.println("4. Excluir Cliente");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarCliente();
                    break;
                case 2:
                    listarTodosClientes();
                    break;
                case 3:
                    atualizarCliente();
                    break;
                case 4:
                    excluirCliente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente(nome, cpf, telefone, email);
        clienteService.cadastrarCliente(cliente);
    }

    private static void listarTodosClientes() {
        System.out.println("\n--- Todos os Clientes ---");
        List<Cliente> clientes = clienteService.listarTodosClientes();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            clientes.forEach(System.out::println);
        }
    }

    private static void atualizarCliente() {
        System.out.println("\n--- Atualizar Cliente ---");
        System.out.print("ID do cliente a ser atualizado: ");
        int id = lerInteiro();
        scanner.nextLine(); // Consumir a nova linha

        System.out.print("Novo Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Novo Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Novo Email: ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente(id, nome, cpf, telefone, email);
        clienteService.atualizarCliente(cliente);
    }

    private static void excluirCliente() {
        System.out.println("\n--- Excluir Cliente ---");
        System.out.print("ID do cliente a ser excluído: ");
        int id = lerInteiro();
        clienteService.excluirCliente(id);
    }

    private static void menuContratos() {
        int opcao;
        do {
            System.out.println("\n--- Gestão de Contratos ---");
            System.out.println("1. Cadastrar Contrato");
            System.out.println("2. Listar Todos os Contratos");
            System.out.println("3. Atualizar Contrato");
            System.out.println("4. Excluir Contrato");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarContrato();
                    break;
                case 2:
                    listarTodosContratos();
                    break;
                case 3:
                    atualizarContrato();
                    break;
                case 4:
                    excluirContrato();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarContrato() {
        System.out.println("\n--- Cadastrar Contrato ---");
        System.out.print("ID do Imóvel: ");
        int idImovel = lerInteiro();
        System.out.print("ID do Cliente: ");
        int idCliente = lerInteiro();
        scanner.nextLine(); // Consumir a nova linha
        System.out.print("Data de Início (AAAA-MM-DD): ");
        String dataInicio = scanner.nextLine();
        System.out.print("Data de Fim (AAAA-MM-DD): ");
        String dataFim = scanner.nextLine();
        System.out.print("Valor do Aluguel: ");
        double valorAluguel = lerDouble();
        System.out.print("Contrato Ativo (true/false): ");
        boolean ativo = lerBoolean();

        Contrato contrato = new Contrato(idImovel, idCliente, dataInicio, dataFim, valorAluguel, ativo);
        contratoService.cadastrarContrato(contrato);
    }

    private static void listarTodosContratos() {
        System.out.println("\n--- Todos os Contratos ---");
        List<Contrato> contratos = contratoService.listarTodosContratos();
        if (contratos.isEmpty()) {
            System.out.println("Nenhum contrato cadastrado.");
        } else {
            contratos.forEach(System.out::println);
        }
    }

    private static void atualizarContrato() {
        System.out.println("\n--- Atualizar Contrato ---");
        System.out.print("ID do contrato a ser atualizado: ");
        int id = lerInteiro();
        scanner.nextLine(); // Consumir a nova linha

        System.out.print("Novo ID do Imóvel: ");
        int idImovel = lerInteiro();
        System.out.print("Novo ID do Cliente: ");
        int idCliente = lerInteiro();
        scanner.nextLine(); // Consumir a nova linha
        System.out.print("Nova Data de Início (AAAA-MM-DD): ");
        String dataInicio = scanner.nextLine();
        System.out.print("Nova Data de Fim (AAAA-MM-DD): ");
        String dataFim = scanner.nextLine();
        System.out.print("Novo Valor do Aluguel: ");
        double valorAluguel = lerDouble();
        System.out.print("Novo status do Contrato Ativo (true/false): ");
        boolean ativo = lerBoolean();

        Contrato contrato = new Contrato(id, idImovel, idCliente, dataInicio, dataFim, valorAluguel, ativo);
        contratoService.atualizarContrato(contrato);
    }

    private static void excluirContrato() {
        System.out.println("\n--- Excluir Contrato ---");
        System.out.print("ID do contrato a ser excluído: ");
        int id = lerInteiro();
        contratoService.excluirContrato(id);
    }

    private static void menuRelatorios() {
        int opcao;
        do {
            System.out.println("\n--- Relatórios ---");
            System.out.println("1. Listar Imóveis Disponíveis para Aluguel");
            System.out.println("2. Listar Contratos Ativos");
            System.out.println("3. Clientes com Mais Contratos");
            System.out.println("4. Contratos Expirando nos Próximos 30 Dias");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    listarImoveisDisponiveis();
                    break;
                case 2:
                    listarContratosAtivos();
                    break;
                case 3:
                    clientesComMaisContratos();
                    break;
                case 4:
                    listarContratosExpirandoEm30Dias();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void listarContratosAtivos() {
        System.out.println("\n--- Contratos Ativos ---");
        List<Contrato> contratos = contratoService.listarContratosAtivos();
        if (contratos.isEmpty()) {
            System.out.println("Nenhum contrato ativo.");
        } else {
            contratos.forEach(System.out::println);
        }
    }

    private static void clientesComMaisContratos() {
        System.out.println("\n--- Clientes com Mais Contratos ---");
        List<Contrato> todosContratos = contratoService.listarTodosContratos();

        if (todosContratos.isEmpty()) {
            System.out.println("Nenhum contrato cadastrado para gerar o relatório.");
            return;
        }

        Map<Integer, Long> contagemContratosPorCliente = todosContratos.stream()
                .collect(Collectors.groupingBy(Contrato::getIdCliente, Collectors.counting()));

        // Encontrar o número máximo de contratos
        long maxContratos = contagemContratosPorCliente.values().stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(0L);

        if (maxContratos == 0) {
            System.out.println("Nenhum cliente com contratos.");
            return;
        }

        System.out.println("Clientes com " + maxContratos + " contrato(s):");
        contagemContratosPorCliente.entrySet().stream()
                .filter(entry -> entry.getValue() == maxContratos)
                .forEach(entry -> {
                    Cliente cliente = clienteService.buscarClientePorId(entry.getKey());
                    if (cliente != null) {
                        System.out.println("- " + cliente.getNome() + " (ID: " + cliente.getId() + ")");
                    } else {
                        System.out.println("- Cliente com ID " + entry.getKey() + " não encontrado.");
                    }
                });
    }

    private static void listarContratosExpirandoEm30Dias() {
        System.out.println("\n--- Contratos Expirando nos Próximos 30 Dias ---");
        List<Contrato> contratos = contratoService.listarContratosExpirandoEm30Dias();
        if (contratos.isEmpty()) {
            System.out.println("Nenhum contrato expirando nos próximos 30 dias.");
        } else {
            contratos.forEach(System.out::println);
        }
    }

    // Métodos auxiliares para leitura de entrada
    private static int lerInteiro() {
        while (true) {
            try {
                int valor = scanner.nextInt();
                scanner.nextLine(); // Consumir a nova linha
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, digite um número inteiro: ");
                scanner.nextLine(); // Limpar o buffer do scanner
            }
        }
    }

    private static double lerDouble() {
        while (true) {
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine(); // Consumir a nova linha
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Por favor, digite um número decimal: ");
                scanner.nextLine(); // Limpar o buffer do scanner
            }
        }
    }

    private static boolean lerBoolean() {
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true")) {
                return true;
            } else if (input.equals("false")) {
                return false;
            } else {
                System.out.print("Entrada inválida. Por favor, digite 'true' ou 'false': ");
            }
        }
    }
}


