package com.automotivesaas.automotive_workshop_saas.core.domain.model.servicio;

import  com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Servicio extends BaseModel {
    private String tenantId;
    private String nombre;
    private String descripcion;
    private CategoriaServicio categoria;
    private BigDecimal precioBase;
    private Integer duracionEstimada; // minutos
    private List<ItemServicio> itemsIncluidos;
    private boolean activo;
}
