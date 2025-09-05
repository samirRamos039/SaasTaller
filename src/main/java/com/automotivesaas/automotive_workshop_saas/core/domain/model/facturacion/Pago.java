package com.automotivesaas.automotive_workshop_saas.core.domain.model.facturacion;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Pago extends BaseModel {
    private String tenantId;
    private String facturaId;
    private String clienteId;
    private BigDecimal monto;
    private LocalDateTime fechaPago;
    private MetodoPago metodo;
    private String referencia;
    private String numeroTarjeta;
    private String autorizacion;
    private String banco;
    private String cuenta;
    private String cheque;
    private EstadoPago estado;
    private String usuarioId;
    private String notas;
}