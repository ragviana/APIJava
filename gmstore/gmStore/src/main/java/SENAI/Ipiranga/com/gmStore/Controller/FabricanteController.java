package SENAI.Ipiranga.com.gmStore.Controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import SENAI.Ipiranga.com.gmStore.Model.Fabricante;
import SENAI.Ipiranga.com.gmStore.Repository.FabricanteRepository;

@RestController
@RequestMapping("/fabricantes")
public class FabricanteController {

    private final FabricanteRepository fabricanteRepository;

    public FabricanteController(FabricanteRepository fabricanteRepository) {
        this.fabricanteRepository = fabricanteRepository;
    }

    // 1. GET: listar todos os fabricantes
    @GetMapping
    public ResponseEntity<List<Fabricante>> getAll() {
        return ResponseEntity.ok(fabricanteRepository.findAll());
    }

    // 2. GET: buscar fabricante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Fabricante> getById(@PathVariable Long id) {
        return fabricanteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. GET: buscar fabricante por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Fabricante>> getByNome(@PathVariable String nome) {
        return ResponseEntity.ok(fabricanteRepository.findByNomeContainingIgnoreCase(nome));
    }

    // 4. POST: cadastrar fabricante
    @PostMapping
    public ResponseEntity<Fabricante> post(@RequestBody Fabricante fabricante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fabricanteRepository.save(fabricante));
    }

    // 5. PUT: atualizar fabricante
    
    @PutMapping
    public ResponseEntity<Fabricante> put(@RequestBody Fabricante fabricante) {
        if (!fabricanteRepository.existsById(fabricante.getId())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fabricanteRepository.save(fabricante));
    
    }

    // 6. DELETE: remover fabricante por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!fabricanteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        fabricanteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
