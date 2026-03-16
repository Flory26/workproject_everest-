package com.general.workProject.service.impl;

import com.general.workProject.dto.CategoriaDTO;
import com.general.workProject.entity.Categoria;
import com.general.workProject.exception.ResourceNotFoundException;
import com.general.workProject.repository.CategoriaRepository;
import com.general.workProject.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    private CategoriaDTO toDTO(Categoria categoria) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(categoria.getId());
        dto.setNome(categoria.getNome());
        dto.setDescrizione(categoria.getDescrizione());
        return dto;
    }

    private Categoria toEntity(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescrizione(dto.getDescrizione());
        return categoria;
    }

    @Override
    public List<CategoriaDTO> getAll() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoriaDTO getById(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria non trovata con id: " + id));
        return toDTO(categoria);
    }

    @Override
    public CategoriaDTO save(CategoriaDTO categoriaDTO) {
        Categoria categoria = toEntity(categoriaDTO);
        return toDTO(categoriaRepository.save(categoria));
    }

    @Override
    public CategoriaDTO update(Long id, CategoriaDTO categoriaDTO) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria non trovata con id: " + id));
        categoria.setNome(categoriaDTO.getNome());
        categoria.setDescrizione(categoriaDTO.getDescrizione());
        return toDTO(categoriaRepository.save(categoria));
    }

    @Override
    public void delete(Long id) {
        categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria non trovata con id: " + id));
        categoriaRepository.deleteById(id);
    }
}
