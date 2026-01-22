package com.ms.usuario.external.service;

import com.ms.usuario.model.dto.HotelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-hotel")
public interface HotelServiceFeing {

    @GetMapping("/hoteles/{hotelId}")
    HotelDto getHotel(@PathVariable String hotelId);

}
