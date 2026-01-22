package com.ms.usuario.service.impl;

import com.ms.usuario.external.service.HotelServiceFeing;
import com.ms.usuario.model.dto.CalificacionDto;
import com.ms.usuario.model.dto.HotelDto;
import com.ms.usuario.model.entity.Usuario;
import com.ms.usuario.exceptions.ResourceNotFoundException;
import com.ms.usuario.repository.UsuarioRepository;
import com.ms.usuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private Logger logger = LoggerFactory.getLogger(UsuarioService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    HotelServiceFeing hotelServiceFeing;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuario saveUsuario(Usuario usuario) {
        String randomUsuarioId = UUID.randomUUID().toString();
        usuario.setUsuarioId(randomUsuarioId);
        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario getUsuario(String usuarioId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Usuario no encontrado con el ID : " + usuarioId));
        // buscar las calificaciones por idUsuario en el ms-calificacion

//        ArrayList<CalificacionDto> calificacionesDelUsuario=restTemplate.
//                getForObject("http://ms-calificacion/calificaciones/usuarios/"+usuario.getUsuarioId(),ArrayList.class);
        CalificacionDto[] calificacionesDelUsuario = restTemplate.getForObject("http://ms-calificacion/calificaciones/usuarios/"+usuario.getUsuarioId(),CalificacionDto[].class);
        logger.info("{}",calificacionesDelUsuario);

        List<CalificacionDto> calificaciones = Arrays.stream(calificacionesDelUsuario).
                collect(Collectors.toList());


        List<CalificacionDto> listaCalificaciones = calificaciones.stream().
                map(calificacion -> {
            System.out.println(calificacion.getHotelId());
            // ----se implementa REST Template
//            ResponseEntity<HotelDto> forEntity = restTemplate.
//                    getForEntity("http://ms-hotel/hoteles/"+calificacion.getHotelId(),HotelDto.class);
//
//            // se obtinen el hotel
//            HotelDto hotelDto=forEntity.getBody();
//            logger.info("Respuesta con codigo de estado : {}",forEntity.getStatusCode());
            //--- fin rest template
            // ++++se implementa Feing
                    HotelDto hotelDto=   hotelServiceFeing.getHotel(calificacion.getHotelId());
            // ++++ fin feing

            calificacion.setHotel(hotelDto);
            return calificacion;
        }).collect(Collectors.toList());

       usuario.setCalificaciones(calificaciones);

        return usuario;

        //return usuarioRepository.findById(usuarioId).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con el ID : " + usuarioId));
    }
}