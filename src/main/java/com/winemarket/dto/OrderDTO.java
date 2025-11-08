package com.winemarket.dto;

import java.util.ArrayList;
import java.util.List;

public class OrderDTO {
    private Long id;
    private String estado;
    private Double total;
    private List<OrderItemDTO> items = new ArrayList<>();

    public OrderDTO(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getEstado(){ return estado; }
    public void setEstado(String estado){ this.estado = estado; }
    public Double getTotal(){ return total; }
    public void setTotal(Double total){ this.total = total; }
    public List<OrderItemDTO> getItems(){ return items; }
    public void setItems(List<OrderItemDTO> items){ this.items = items; }
}
