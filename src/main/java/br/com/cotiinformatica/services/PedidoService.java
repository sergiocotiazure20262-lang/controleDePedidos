package br.com.cotiinformatica.services;

import br.com.cotiinformatica.entities.Cliente;
import br.com.cotiinformatica.entities.Pedido;
import br.com.cotiinformatica.entities.Produto;
import br.com.cotiinformatica.repositories.ClienteRepository;
import br.com.cotiinformatica.repositories.PedidoRepository;
import br.com.cotiinformatica.repositories.ProdutoRepository;

import java.util.List;

public class PedidoService {

    public void criarPedido(Pedido pedido, Cliente cliente, List<Produto> produtos) {

        var clienteRepository = new ClienteRepository();
        var produtoRepository = new ProdutoRepository();
        var pedidoRepository = new PedidoRepository();

        try {

            //Verificar se há pelo menos 1 produto
            if(produtos.isEmpty()) {
                System.out.println("\nNão há produtos adicionados neste pedido.");
                return;
            }

            //Verificar se o email do cliente já está cadastrado no banco de dados
            if(clienteRepository.emailExistente(cliente.getEmail())) {
                System.out.println("\nO email informado já está cadastrado.");
                return;
            }

            //Cadastrar o cliente
            var idCliente = clienteRepository.criar(cliente);
            cliente.setId(idCliente);

            //Cadastrar os produtos
            for(var produto : produtos) {
                var idProduto = produtoRepository.criar(produto);
                produto.setId(idProduto);
            }

            //Criar o pedido
            pedido.setCliente(cliente); //Associando o pedido ao cliente
            pedido.setProdutos(produtos); //Associando o pedido aos produtos

            var idPedido = pedidoRepository.criar(pedido);
            pedido.setId(idPedido);

            System.out.println("\nPèdido cadastrado com sucesso: " + pedido.getId());
        }
        catch(Exception e) {
            System.out.println("\nFalha: " + e.getMessage());
        }
    }
}
