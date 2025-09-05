package com.automotivesaas.automotive_workshop_saas.core.domain.model.reporte;

import lombok.Data;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@SuperBuilder
public class MetricaDashboard {
    private String tenantId;
    private LocalDateTime fecha;
    private Integer totalClientes;
    private Integer totalVehiculos;
    private Integer citasHoy;
    private Integer citasCompletadas;
    private Integer citasPendientes;
    private BigDecimal ventasHoy;
    private BigDecimal ventasMes;
    private Integer ordenesTrabajo;
    private Integer productosStockBajo;
    private BigDecimal ingresosMes;
    private BigDecimal gastosMes;
    private BigDecimal utilidadMes;
}