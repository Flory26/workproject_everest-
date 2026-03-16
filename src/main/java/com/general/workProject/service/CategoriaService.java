package com.general.workProject.service;

import com.general.workProject.dto.CategoriaDTO;
import java.util.List;

public interface CategoriaService {

    List<CategoriaDTO> getAll();

    CategoriaDTO getById(Long id);

    CategoriaDTO save(CategoriaDTO categoriaDTO);

    CategoriaDTO update(Long id, CategoriaDTO categoriaDTO);

    void delete(Long id);
}