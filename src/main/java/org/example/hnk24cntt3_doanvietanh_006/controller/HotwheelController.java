package org.example.hnk24cntt3_doanvietanh_006.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelRequestDTO;
import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelResponseDTO;
import org.example.hnk24cntt3_doanvietanh_006.service.HotwheelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotwheels")
@RequiredArgsConstructor
public class HotwheelController {
    private final HotwheelService hotwheelService;

    @PostMapping
    public ResponseEntity<HotwheelResponseDTO> create(@Valid @RequestBody HotwheelRequestDTO requestDTO) {
        return new ResponseEntity<>(hotwheelService.creteHotwheel(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HotwheelResponseDTO>> getAll() {
        return new ResponseEntity<>(hotwheelService.getAllHotwheels(), HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<HotwheelResponseDTO> updateAll(@PathVariable Long id, @Valid @RequestBody HotwheelRequestDTO requestDTO) {
        return new ResponseEntity<>(hotwheelService.updateAll(id, requestDTO), HttpStatus.OK);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<HotwheelResponseDTO> updatePartial(@PathVariable Long id, @RequestBody HotwheelRequestDTO requestDTO) {
        return new ResponseEntity<>(hotwheelService.updatePartial(id, requestDTO), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        hotwheelService.deleteHotwheel(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
