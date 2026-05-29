package org.example.hnk24cntt3_doanvietanh_006.service;

import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelRequestDTO;
import org.example.hnk24cntt3_doanvietanh_006.model.dto.HotwheelResponseDTO;
import org.example.hnk24cntt3_doanvietanh_006.model.entity.Hotwheel;
import org.example.hnk24cntt3_doanvietanh_006.service.impl.HotwheelServiceImpl;

import java.util.List;

public interface HotwheelService {
    HotwheelResponseDTO creteHotwheel(HotwheelRequestDTO requestDTO);
    List<HotwheelResponseDTO> getAllHotwheels();
    HotwheelResponseDTO updateAll(Long id, HotwheelRequestDTO requestDTO);
    HotwheelResponseDTO updatePartial(Long id, HotwheelRequestDTO requestDTO);
    void deleteHotwheel(Long id);
}
