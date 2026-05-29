package org.example.hnk24cntt3_doanvietanh_006.service.impl;

import com.fasterxml.jackson.databind.util.BeanUtil;
import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelRequestDTO;
import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelResponseDTO;
import org.example.hnk24cntt3_doanvietanh_006.model.entity.Conditions;
import org.example.hnk24cntt3_doanvietanh_006.model.entity.Hotwheel;
import org.example.hnk24cntt3_doanvietanh_006.repository.HotwheelRepository;
import org.example.hnk24cntt3_doanvietanh_006.service.HotwheelService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotwheelServiceImpl implements HotwheelService {
    private final HotwheelRepository hotwheelRepository;

    private HotwheelResponseDTO mapToDTO(Hotwheel entity){
        HotwheelResponseDTO dto  = new HotwheelResponseDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }


    @Override
    public HotwheelResponseDTO creteHotwheel(HotwheelRequestDTO requestDTO) {
        Hotwheel hotwheel = new Hotwheel();
        BeanUtils.copyProperties(requestDTO, hotwheel);
        Hotwheel savedHotwheel = hotwheelRepository.save(hotwheel);
        return mapToDTO(savedHotwheel);
    }

    @Override
    public List<HotwheelResponseDTO> getAllHotwheels() {
        List<Hotwheel> hotwheels = hotwheelRepository.findByIsDeletedFalse();
        return hotwheels.stream().map(this::mapToDTO).toList();
    }

    @Override
    public HotwheelResponseDTO updateAll(Long id, HotwheelRequestDTO requestDTO) {
        Hotwheel hotwheel = hotwheelRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Hotwheel not found"));
        BeanUtils.copyProperties(requestDTO, hotwheel);
        Hotwheel updatedHotwheel = hotwheelRepository.save(hotwheel);
        return mapToDTO(updatedHotwheel);
    }

    @Override
    public HotwheelResponseDTO updatePartial(Long id, HotwheelRequestDTO requestDTO) {
        Hotwheel hotwheel = hotwheelRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Hotwheel not found"));
        if (requestDTO.getModel() != null) {
            hotwheel.setModel(requestDTO.getModel());
        }
        if (requestDTO.getCollection() != null) {
            hotwheel.setCollection(requestDTO.getCollection());
        }
        if (requestDTO.getYear() != null) {
            hotwheel.setYear(requestDTO.getYear());
        }
        if (requestDTO.getCondition() != null) {
            hotwheel.setCondition(Conditions.valueOf(requestDTO.getCondition()));
        }
        Hotwheel updatedHotwheel = hotwheelRepository.save(hotwheel);
        return mapToDTO(updatedHotwheel);

    }

    @Override
    public void deleteHotwheel(Long id) {
        Hotwheel hotwheel = hotwheelRepository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new RuntimeException("Hotwheel not found"));
        hotwheel.setDeleted(true);
        hotwheelRepository.save(hotwheel);
    }
}
