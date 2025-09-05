package com.automotivesaas.automotive_workshop_saas.core.domain.model.servicio;


import lombok.Data;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public class ItemServicio {
    private String productoId;
    private Integer cantidad;
    private String descripcion;
    private String notas;
}
