package com.automotivesaas.automotive_workshop_saas.core.domain.model.inventario;


import com.automotivesaas.automotive_workshop_saas.core.domain.model.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;
import java.math.BigDecimal;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class Producto extends BaseModel {
    private String tenantId;
    private String codigo;
    private String nombre;
    private String descripcion;
    private CategoriaProducto categoria;
    private String marca;
    private String modelo;
    private Integer stockActual;
    private Integer stockMinimo;
    private Integer stockMaximo;
    private BigDecimal precioCosto;
    private BigDecimal precioVenta;
    private String unidadMedida;
    private String ubicacionAlmacen;
    private String numeroSerie;
    private String proveedorId;
    private boolean activo;
}