package com.ms.usuario.external.service;

import com.ms.usuario.model.dto.CalificacionDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ms-calificacion")
public interface CalificacionServiceFeing {


    @PostMapping
    public ResponseEntity<CalificacionDto> guardarCalificacion(CalificacionDto calificacion);

    @PostMapping("/calificaciones/{calificacionId}")
    public ResponseEntity<CalificacionDto> actualizarCalificacion(@PathVariable String calificacionId,CalificacionDto calificacion);

    @DeleteMapping("/calificaciones/{calificacionId}")
    public void eliminarCalificacion(@PathVariable String calificacionId);
}
