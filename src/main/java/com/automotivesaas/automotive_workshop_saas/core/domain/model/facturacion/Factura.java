package com.automotivesaas.automotive_workshop_saas.core.domain.model.facturacion;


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
public class Factura extends BaseModel {
    private String tenantId;
    private String numeroFactura;
    private String clienteId;
    private String ordenTrabajoId;
    private LocalDateTime fechaEmision;
    private LocalDateTime fechaVencimiento;
    private EstadoFactura estado;
    private String formaPago;
    private List<ItemFactura> items;
    private BigDecimal subtotal;
    private BigDecimal impuestos;
    private BigDecimal descuentos;
    private BigDecimal total;
    private String terminos;
    private String notas;
    private String usuarioId;
}