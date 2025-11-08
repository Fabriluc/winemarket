package com.winemarket.dto;

public class OrderItemDTO {
    private Long vinoId;
    private String nombre;
    private Double precio;
    private Integer cantidad;

    public OrderItemDTO() {}
    // getters/setters
    public Long getVinoId(){ return vinoId; }
    public void setVinoId(Long vinoId){ this.vinoId = vinoId; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public Double getPrecio(){ return precio; }
    public void setPrecio(Double precio){ this.precio = precio; }
    public Integer getCantidad(){ return cantidad; }
    public void setCantidad(Integer cantidad){ this.cantidad = cantidad; }
}
