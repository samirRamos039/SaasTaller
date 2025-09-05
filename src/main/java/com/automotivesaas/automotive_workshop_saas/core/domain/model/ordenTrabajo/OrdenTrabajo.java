package com.automotivesaas.automotive_workshop_saas.core.domain.model.ordenTrabajo;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class OrdenTrabajo extends BaseModel {
    private String tenantId;
    private String citaId;
    private String clienteId;
    private String vehiculoId;
    private String mecanicoId;
    private EstadoOrden estado;
    private String diagnostico;
    private String recomendaciones;
    private List<ItemOrden> items;
    private BigDecimal subtotal;
    private BigDecimal impuestos;
    private BigDecimal descuento;
    private BigDecimal total;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Integer kilometrajeEntrada;
    private Integer kilometrajeSalida;
    private String observaciones;
}