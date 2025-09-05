package com.automotivesaas.automotive_workshop_saas.core.domain.model.facturacion;


import lombok.Data;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;

@Data
@SuperBuilder
public class ItemFactura {
    private String productoId;
    private String servicioId;
    private String descripcion;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal descuento;
    private BigDecimal impuesto;
    private BigDecimal total;
    private String tipo; // PRODUCTO, SERVICIO
}