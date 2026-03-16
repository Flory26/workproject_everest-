package com.general.workProject.service;

import com.general.workProject.dto.ItemDTO;
import org.springframework.data.domain.Page;
import java.util.List;

public interface ItemService {

    List<ItemDTO> getAll();

    ItemDTO getById(Long id);

    ItemDTO save(ItemDTO itemDTO);

    ItemDTO update(Long id, ItemDTO itemDTO);

    void delete(Long id);

    List<ItemDTO> searchByNome(String nome);

    List<ItemDTO> searchByFasciaPrezzo(Double prezzoMin, Double prezzoMax);

    List<ItemDTO> searchByCategoria(Long categoriaId);

    Page<ItemDTO> getAllPaged(int page, int size, String sortBy);
}