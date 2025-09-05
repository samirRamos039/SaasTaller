package com.automotivesaas.automotive_workshop_saas.core.domain.model.tenant;


import lombok.Data;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public class ConfiguracionTenant {
    private String moneda;
    private String zonaHoraria;
    private Double ivaPorcentaje;
    private Integer diasVencimientoFactura;
    private boolean facturacionElectronica;
    private boolean controlStock;
    private boolean alertasStockMinimo;
}