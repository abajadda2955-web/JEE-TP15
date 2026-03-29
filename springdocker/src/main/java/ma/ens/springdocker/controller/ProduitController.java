package ma.ens.springdocker.controller;

import ma.ens.springdocker.entity.Produit;
import ma.ens.springdocker.repository.ProduitRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository repository;

    public ProduitController(ProduitRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Produit> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Produit save(@RequestBody Produit p) {
        return repository.save(p);
    }
}