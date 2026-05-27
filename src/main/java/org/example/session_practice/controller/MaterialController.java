package org.example.session_practice.controller;

import jakarta.validation.Valid;
import org.example.session_practice.model.dto.MaterialCreateDTO;
import org.example.session_practice.model.dto.MaterialUpdateDTO;
import org.example.session_practice.model.entity.Material;
import org.example.session_practice.service.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/materials")
public class MaterialController {
    @Autowired
    private MaterialService materialService;

    @PostMapping
    public ResponseEntity<?> addMaterial(@Valid @RequestBody MaterialCreateDTO materialCreateDTO){
        return materialService.addMaterial(materialCreateDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMaterial(@PathVariable Long id ,@Valid @RequestBody MaterialUpdateDTO materialUpdateDTO){
        return materialService.updateMaterial(id,materialUpdateDTO);
    }
}

