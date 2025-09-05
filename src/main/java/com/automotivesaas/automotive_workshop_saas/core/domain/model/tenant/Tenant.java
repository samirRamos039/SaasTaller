package com.automotivesaas.automotive_workshop_saas.core.domain.model.tenant;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Tenant extends BaseModel {
    private String nombre;
    private String subdominio;
    private String ruc;
    private String direccion;
    private String telefono;
    private String email;
    private PlanType plan;
    
    public enum PlanType {
        BASICO, PREMIUM, EMPRESARIAL
    }
}
