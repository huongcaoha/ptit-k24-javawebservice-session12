package org.example.session_practice.service;

import org.example.session_practice.exception.NotFoundException;
import org.example.session_practice.model.constant.Status;
import org.example.session_practice.model.dto.MaterialCreateDTO;
import org.example.session_practice.model.dto.MaterialUpdateDTO;
import org.example.session_practice.model.entity.Material;
import org.example.session_practice.repository.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class MaterialService {
    @Autowired
    private MaterialRepository materialRepository;

    public ResponseEntity<?> addMaterial(MaterialCreateDTO materialCreateDTO){
        try {
            Material newMaterial = Material
                    .builder()
                    .name(materialCreateDTO.getName())
                    .category(materialCreateDTO.getCategory())
                    .quantity(materialCreateDTO.getQuantity())
                    .status(Status.IN_STOCK)
                    .is_deleted(false)
                    .build();
            return new ResponseEntity<>(materialRepository.save(newMaterial), HttpStatus.CREATED);
        }catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public Material findById(Long id){
        return materialRepository.findById(id).orElseThrow(() -> new NotFoundException("Id " + id + " không tồn tại"));
    }

    public ResponseEntity<?> updateMaterial(Long id ,MaterialUpdateDTO materialUpdateDTO){
        Material oldMaterial = findById(id);
        oldMaterial.setName(materialUpdateDTO.getName());
        oldMaterial.setCategory(materialUpdateDTO.getCategory());
        oldMaterial.setQuantity(materialUpdateDTO.getQuantity());
        oldMaterial.setStatus(materialUpdateDTO.getStatus());
        Material newMaterial = materialRepository.save(oldMaterial);
        return new ResponseEntity<>(newMaterial, HttpStatus.OK);
    }
}
