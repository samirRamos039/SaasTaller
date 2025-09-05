package com.automotivesaas.automotive_workshop_saas.core.domain.model.cita;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;
import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Cita extends BaseModel {
    private String tenantId;
    private String clienteId;
    private String vehiculoId;
    private String mecanicoId;
    private LocalDateTime fechaHora;
    private EstadoCita estado;
    private String notas;
    private List<String> serviciosIds;
    private Integer duracionEstimada;
    private LocalDateTime fechaHoraFin;
    private PrioridadCita prioridad;
}