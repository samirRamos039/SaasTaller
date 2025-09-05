package com.automotivesaas.automotive_workshop_saas.core.domain.model.reporte;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Reporte extends BaseModel {
    private String tenantId;
    private String nombre;
    private TipoReporte tipo;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private Map<String, Object> parametros;
    private String formato; // PDF, EXCEL, CSV
    private EstadoReporte estado;
    private String urlArchivo;
    private String usuarioId;
    private Map<String, Object> datos;
    private Integer tiempoGeneracion; // segundos
}