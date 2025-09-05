package com.automotivesaas.automotive_workshop_saas.core.domain.model.inventario;

import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Proveedor extends BaseModel {
    private String tenantId;
    private String ruc;
    private String nombre;
    private String direccion;
    private String telefono;
    private String email;
    private String contacto;
    private String telefonoContacto;
    private String emailContacto;
    private String terminosPago;
    private Integer diasCredito;
    private String observaciones;
    private CategoriaProveedor categoria;
}