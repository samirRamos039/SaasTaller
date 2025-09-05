package com.automotivesaas.automotive_workshop_saas.core.domain.model.notificacion;

import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Notificacion extends BaseModel {
    private String tenantId;
    private String usuarioId;
    private String titulo;
    private String mensaje;
    private TipoNotificacion tipo;
    private String entidadId;
    private TipoEntidad tipoEntidad;
    private boolean leida;
    private LocalDateTime fechaLeida;
    private PrioridadNotificacion prioridad;
    private String accion;
    private String url;
}