package com.automotivesaas.automotive_workshop_saas.core.domain.model.ordenTrabajo;


import lombok.Data;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;

@Data
@SuperBuilder
public class ItemOrden {
    private String productoId;
    private String servicioId;
    private String descripcion;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal descuento;
    private BigDecimal total;
    private String tipo; // PRODUCTO, SERVICIO, MANO_OBRA
    private String estado; // PENDIENTE, COMPLETADO
    private String notas;
}