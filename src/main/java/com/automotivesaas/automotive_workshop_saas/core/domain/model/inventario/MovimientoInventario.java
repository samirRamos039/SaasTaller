package com.automotivesaas.automotive_workshop_saas.core.domain.model.inventario;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class MovimientoInventario extends BaseModel {
    private String tenantId;
    private String productoId;
    private TipoMovimiento tipo;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private String referenciaId;
    private TipoReferencia tipoReferencia;
    private String almacenOrigen;
    private String almacenDestino;
    private String motivo;
    private String usuarioId;
    private Integer stockAnterior;
    private Integer stockNuevo;
}