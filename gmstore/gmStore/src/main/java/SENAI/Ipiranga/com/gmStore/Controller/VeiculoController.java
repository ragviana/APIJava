package SENAI.Ipiranga.com.gmStore.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import SENAI.Ipiranga.com.gmStore.Model.Veiculo;
import SENAI.Ipiranga.com.gmStore.Repository.VeiculoRepository;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoRepository veiculoRepository;

    public VeiculoController(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    // 1. GET: listar todos os veículos
    @GetMapping
    public ResponseEntity<List<Veiculo>> getAll() {
        return ResponseEntity.ok(veiculoRepository.findAll());
    }

    // 2. GET: buscar veículo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> getById(@PathVariable Long id) {
        return veiculoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. GET: buscar veículo por modelo (ou marca)
    @GetMapping("/modelo/{modelo}")
    public ResponseEntity<List<Veiculo>> getByModelo(@PathVariable String modelo) {
        return ResponseEntity.ok(veiculoRepository.findByModeloContainingIgnoreCase(modelo));
    }

    // 4. POST: cadastrar veículo
    @PostMapping
    public ResponseEntity<Veiculo> post(@RequestBody Veiculo veiculo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(veiculoRepository.save(veiculo));
    }

    // 5. PUT: atualizar veículo
    @PutMapping
    public ResponseEntity<Veiculo> put(@RequestBody Veiculo veiculo) {
        if (!veiculoRepository.existsById(veiculo.getId())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(veiculoRepository.save(veiculo));
    }

    // 6. DELETE: remover veículo por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!veiculoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        veiculoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}