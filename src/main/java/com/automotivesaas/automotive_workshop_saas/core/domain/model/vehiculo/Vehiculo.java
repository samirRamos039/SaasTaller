package com.automotivesaas.automotive_workshop_saas.core.domain.model.vehiculo;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Vehiculo extends BaseModel {
    private String tenantId;
    private String clienteId;
    private String marca;
    private String modelo;
    private Integer año;
    private String placa;
    private String vin;
    private String color;
    private Integer kilometraje;
    private TipoCombustible tipoCombustible;
    private String numeroMotor;
    private String numeroChasis;
    private String observaciones;
}