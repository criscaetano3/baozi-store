package com.baozistore.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozistore.model.Cliente;
import com.baozistore.model.Produto;
import com.baozistore.model.Pedido;

import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.ProdutoRepository;
import com.baozistore.repository.PedidoRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    // Injeção de dependências
    public PedidoController(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // =========================================
    // DTO PARA RECEBER OS DADOS DO PEDIDO
    // =========================================

    public record PedidoRequest(

        @NotNull(message = "O cliente é obrigatório")
        @Positive
        Long clienteId,

        @NotNull(message = "O produto é obrigatório")
        @Positive
        Long produtoId,

        @NotNull(message = "A quantidade é obrigatória")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade

    ) {}

    // =========================================
    // CADASTRAR PEDIDO
    // =========================================

    @PostMapping
    public ResponseEntity<?> cadastrar(
            @Valid @RequestBody PedidoRequest dados) {

        Cliente cliente = clienteRepository
                .findById(dados.clienteId())
                .orElse(null);

        if (cliente == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Cliente não encontrado.");
        }

        Produto produto = produtoRepository
                .findById(dados.produtoId())
                .orElse(null);

        if (produto == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Produto não encontrado.");
        }

        if (!Boolean.TRUE.equals(produto.getEstoque())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Produto indisponível em estoque.");
        }

        Pedido pedido = new Pedido(
                cliente,
                produto,
                dados.quantidade()
        );

        Pedido novoPedido = pedidoRepository.save(pedido);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoPedido);
    }

    // =========================================
    // LISTAR TODOS OS PEDIDOS
    // =========================================

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {

        return ResponseEntity.ok(
                pedidoRepository.findAll()
        );
    }

    // =========================================
    // BUSCAR PEDIDO POR ID
    // =========================================

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(
            @PathVariable Long id) {

        return pedidoRepository.findById(id)
                .map(pedido -> ResponseEntity.ok(pedido))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // =========================================
    // EXCLUIR PEDIDO
    // =========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        pedidoRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}