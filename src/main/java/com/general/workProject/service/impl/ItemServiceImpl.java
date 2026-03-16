package com.general.workProject.service.impl;

import com.general.workProject.dto.ItemDTO;
import com.general.workProject.entity.Item;
import com.general.workProject.entity.Categoria;
import com.general.workProject.exception.ResourceNotFoundException;
import com.general.workProject.repository.ItemRepository;
import com.general.workProject.repository.CategoriaRepository;
import com.general.workProject.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    private ItemDTO toDTO(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setNome(item.getNome());
        dto.setDescrizione(item.getDescrizione());
        dto.setPrezzo(item.getPrezzo());
        dto.setQuantita(item.getQuantita());
        dto.setDataCreazione(item.getDataCreazione());
        if (item.getCategoria() != null) {
            dto.setCategoriaId(item.getCategoria().getId());
            dto.setCategoriaNome(item.getCategoria().getNome());
        }
        return dto;
    }

    private Item toEntity(ItemDTO dto) {
        Item item = new Item();
        item.setNome(dto.getNome());
        item.setDescrizione(dto.getDescrizione());
        item.setPrezzo(dto.getPrezzo());
        item.setQuantita(dto.getQuantita());
        item.setDataCreazione(LocalDateTime.now());
        if (dto.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoria non trovata con id: " + dto.getCategoriaId()));
            item.setCategoria(categoria);
        }
        return item;
    }

    @Override
    public List<ItemDTO> getAll() {
        return itemRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ItemDTO getById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item non trovato con id: " + id));
        return toDTO(item);
    }

    @Override
    public ItemDTO save(ItemDTO itemDTO) {
        Item item = toEntity(itemDTO);
        return toDTO(itemRepository.save(item));
    }

    @Override
    public ItemDTO update(Long id, ItemDTO itemDTO) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item non trovato con id: " + id));
        item.setNome(itemDTO.getNome());
        item.setDescrizione(itemDTO.getDescrizione());
        item.setPrezzo(itemDTO.getPrezzo());
        item.setQuantita(itemDTO.getQuantita());
        if (itemDTO.getCategoriaId() != null) {
            Categoria categoria = categoriaRepository.findById(itemDTO.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoria non trovata con id: " + itemDTO.getCategoriaId()));
            item.setCategoria(categoria);
        }
        return toDTO(itemRepository.save(item));
    }

    @Override
    public void delete(Long id) {
        itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item non trovato con id: " + id));
        itemRepository.deleteById(id);
    }
    
    @Override
    public List<ItemDTO> searchByNome(String nome) {
        return itemRepository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ItemDTO> searchByFasciaPrezzo(Double prezzoMin, Double prezzoMax) {
        return itemRepository.findByPrezzoGreaterThanEqualAndPrezzoLessThanEqual(prezzoMin, prezzoMax)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ItemDTO> searchByCategoria(Long categoriaId) {
        return itemRepository.findByCategoriaId(categoriaId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public Page<ItemDTO> getAllPaged(int page, int size, String sortBy) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortBy));
        return itemRepository.findAll(pageRequest)
                .map(this::toDTO);
    }
}
