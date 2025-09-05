package com.automotivesaas.automotive_workshop_saas.core.domain.model.usuario;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.util.List;
import java.time.LocalDateTime;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Usuario extends BaseModel {
    private String tenantId;
    private String nombre;
    private String email;
    private String password;
    private String telefono;
    private RolUsuario rol;
    private List<Permiso> permisos;
    private boolean emailVerificado;
    private LocalDateTime ultimoLogin;
}