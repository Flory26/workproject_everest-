package com.general.workProject.controller;

import org.springframework.data.domain.Page;
import com.general.workProject.dto.ItemDTO;
import com.general.workProject.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping
    public List<ItemDTO> getAll() {
        return itemService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getById(id));
    }
    
    @GetMapping("/paged")
    public ResponseEntity<Page<ItemDTO>> getAllPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        return ResponseEntity.ok(itemService.getAllPaged(page, size, sortBy));
    }
    

    @PostMapping
    public ResponseEntity<ItemDTO> create(@Valid @RequestBody ItemDTO itemDTO) {
        return ResponseEntity.ok(itemService.save(itemDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemDTO> update(@PathVariable Long id, @Valid @RequestBody ItemDTO itemDTO) {
        return ResponseEntity.ok(itemService.update(id, itemDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/nome")
    public ResponseEntity<List<ItemDTO>> searchByNome(@RequestParam String nome) {
        return ResponseEntity.ok(itemService.searchByNome(nome));
    }

    @GetMapping("/search/prezzo")
    public ResponseEntity<List<ItemDTO>> searchByFasciaPrezzo(
            @RequestParam Double prezzoMin,
            @RequestParam Double prezzoMax) {
        return ResponseEntity.ok(itemService.searchByFasciaPrezzo(prezzoMin, prezzoMax));
    }

    @GetMapping("/search/categoria")
    public ResponseEntity<List<ItemDTO>> searchByCategoria(@RequestParam Long categoriaId) {
        return ResponseEntity.ok(itemService.searchByCategoria(categoriaId));
    }
}