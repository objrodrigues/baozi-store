package dev.objrodrigues.baozistore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.objrodrigues.baozistore.model.Pedido;
import dev.objrodrigues.baozistore.repository.ClienteRepository;
import dev.objrodrigues.baozistore.repository.PedidoRepository;
import dev.objrodrigues.baozistore.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Pedido pedido) {
        if (!clienteRepository.existsById(pedido.getClienteId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro: Cliente com ID " + pedido.getClienteId() + " não encontrado.");
        }

        if (!produtoRepository.existsById(pedido.getProdutoId())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erro: Produto com ID " + pedido.getProdutoId() + " não encontrado.");
        }

        Pedido novoPedido = repository.save(pedido);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        List<Pedido> pedidos = repository.findAll();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Pedido com ID " + id + " não encontrado.");
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> apagar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Pedido com ID " + id + " não encontrado.");
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}