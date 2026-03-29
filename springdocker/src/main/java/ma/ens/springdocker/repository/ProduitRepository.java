package ma.ens.springdocker.repository;

import ma.ens.springdocker.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}