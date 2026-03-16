package com.general.workProject.repository;

import com.general.workProject.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByNomeContainingIgnoreCase(String nome);

    List<Item> findByPrezzoGreaterThanEqualAndPrezzoLessThanEqual(Double prezzoMin, Double prezzoMax);

    List<Item> findByCategoriaId(Long categoriaId);
}