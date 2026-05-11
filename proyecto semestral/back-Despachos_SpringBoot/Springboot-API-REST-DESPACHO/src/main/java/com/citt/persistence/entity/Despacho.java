package com.citt.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Despacho {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idDespacho;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaDespacho;

    private String patenteCamion;

    private int intento;

    private Long idCompra;

    private String direccionCompra;

    private Long valorCompra;

    private boolean despachado = false;

    

    public Long getIdDespacho() {
        return idDespacho;
    }

    public LocalDate getFechaDespacho() {
        return fechaDespacho;
    }

    public String getPatenteCamion() {
        return patenteCamion;
    }

    public int getIntento() {
        return intento;
    }

    public Long getIdCompra() {
        return idCompra;
    }

    public String getDireccionCompra() {
        return direccionCompra;
    }

    public Long getValorCompra() {
        return valorCompra;
    }

    public boolean isDespachado() {
        return despachado;
    }

    

    public void setIdDespacho(Long idDespacho) {
        this.idDespacho = idDespacho;
    }

    public void setFechaDespacho(LocalDate fechaDespacho) {
        this.fechaDespacho = fechaDespacho;
    }

    public void setPatenteCamion(String patenteCamion) {
        this.patenteCamion = patenteCamion;
    }

    public void setIntento(int intento) {
        this.intento = intento;
    }

    public void setIdCompra(Long idCompra) {
        this.idCompra = idCompra;
    }

    public void setDireccionCompra(String direccionCompra) {
        this.direccionCompra = direccionCompra;
    }

    public void setValorCompra(Long valorCompra) {
        this.valorCompra = valorCompra;
    }

    public void setDespachado(boolean despachado) {
        this.despachado = despachado;
    }
}