package com.winemarket.dto;

public class CartItemDTO {
    private Long vinoId;
    private Integer cantidad;

    public CartItemDTO() {}
    public CartItemDTO(Long vinoId, Integer cantidad){ this.vinoId = vinoId; this.cantidad = cantidad; }

    public Long getVinoId(){ return vinoId; }
    public void setVinoId(Long vinoId){ this.vinoId = vinoId; }
    public Integer getCantidad(){ return cantidad; }
    public void setCantidad(Integer cantidad){ this.cantidad = cantidad; }
}
