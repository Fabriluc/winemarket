package com.winemarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vinoId;
    private String nombre;
    private Double precio;
    private Integer cantidad;

    public OrderItem() {}
    // getters/setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public Long getVinoId(){ return vinoId; }
    public void setVinoId(Long vinoId){ this.vinoId = vinoId; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }
    public Double getPrecio(){ return precio; }
    public void setPrecio(Double precio){ this.precio = precio; }
    public Integer getCantidad(){ return cantidad; }
    public void setCantidad(Integer cantidad){ this.cantidad = cantidad; }
}
