package com.automotivesaas.automotive_workshop_saas.core.domain.model.usuario;



public enum Permiso {
    // Gestión de clientes
    CLIENTE_CREAR, CLIENTE_EDITAR, CLIENTE_ELIMINAR, CLIENTE_VER,
    
    // Gestión de vehículos
    VEHICULO_CREAR, VEHICULO_EDITAR, VEHICULO_ELIMINAR, VEHICULO_VER,
    
    // Citas y agendamiento
    CITA_CREAR, CITA_EDITAR, CITA_CANCELAR, CITA_VER,
    
    // Órdenes de trabajo
    ORDEN_CREAR, ORDEN_EDITAR, ORDEN_ELIMINAR, ORDEN_VER,
    
    // Inventario
    INVENTARIO_CREAR, INVENTARIO_EDITAR, INVENTARIO_ELIMINAR, INVENTARIO_VER,
    
    // Facturación
    FACTURA_CREAR, FACTURA_EDITAR, FACTURA_ANULAR, FACTURA_VER,
    
    // Reportes
    REPORTE_GENERAR, REPORTE_VER,
    
    // Configuración
    CONFIGURACION_EDITAR,
    
    // Administración
    USUARIO_CREAR, USUARIO_EDITAR, USUARIO_ELIMINAR, USUARIO_VER
}