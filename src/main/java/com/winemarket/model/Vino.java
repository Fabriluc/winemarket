package com.winemarket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vinos")
public class Vino {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tipo;
    private Integer anio;
    private Double precio;
    private Integer stock;
    @Column(length = 1000)
    private String descripcion;
    private String imagenUrl;

    @ManyToOne
    private User bodega;

    public Vino() {}

    public Vino(Long id, String nombre, String tipo, Integer anio, Double precio, Integer stock, String descripcion, String imagenUrl, User bodega) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.anio = anio;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.imagenUrl = imagenUrl;
        this.bodega = bodega;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public User getBodega() { return bodega; }
    public void setBodega(User bodega) { this.bodega = bodega; }
}
