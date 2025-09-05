package com.automotivesaas.automotive_workshop_saas.core.domain.model.cliente;



import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.time.LocalDateTime;
import java.util.List;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Cliente extends BaseModel {
    private String tenantId;
    private String identificacion;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private TipoIdentificacion tipoIdentificacion;
    private List<String> vehiculosIds; // IDs de vehículos
    private String notas;
    private LocalDateTime fechaNacimiento;
}
