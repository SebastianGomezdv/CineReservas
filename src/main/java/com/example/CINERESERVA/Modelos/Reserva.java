package com.example.CINERESERVA.Modelos;

import com.example.CINERESERVA.Ayudas.Estado;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table (name = "reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigoReserva", nullable = false, unique = true, length = 15)
    private String codigoReserva;

    @Column(name = "fechaHora", nullable = false, unique = false)
    private LocalDateTime fechaHora;

    @Column(name = "cantidadBoletos", nullable = false, unique = false)
    private Integer cantidadBoletos;

    @Column(name = "precioUnitario", nullable = false, unique = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "total", nullable = false, unique = false, precision = 10, scale = 2)
    private BigDecimal total;

    @Column(name = "metodoPago", nullable = false, unique = false, length = 15)
    private String metodoPago;

    @Column(name = "asientos", nullable = false, unique = false, length = 10)
    private String asientos;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, unique = false)
    private Estado estado;

    @Column(name = "canalVenta", nullable = false, unique = false, length = 20)
    private String canalVenta;

    @Column(name = "notas", nullable = true, unique = false, length = 50)
    private String notas;

    //RELACIONANDOME CON CLIENTE
    @ManyToOne
    @JoinColumn(name = "fk_cliente", referencedColumnName = "id")
    @JsonBackReference(value = "relacionclientereserva")
    private Cliente cliente;

    //RELACIONANDOME CON PELICULA
    @ManyToOne
    @JoinColumn(name = "fk_pelicula", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpeliculareserva")
    private Pelicula pelicula;

    //RELACIONADOME CON SALA
    @ManyToOne
    @JoinColumn(name = "fk_sala", referencedColumnName = "id")
    @JsonBackReference(value = "relacionsalareserva")
    private Sala sala;


    public Reserva() {
    }

    public Reserva(Integer id, String codigoReserva, LocalDateTime fechaHora, Integer cantidadBoletos, BigDecimal precioUnitario, BigDecimal total, String metodoPago, String asientos, Estado estado, String canalVenta, String notas) {
        this.id = id;
        this.codigoReserva = codigoReserva;
        this.fechaHora = fechaHora;
        this.cantidadBoletos = cantidadBoletos;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.metodoPago = metodoPago;
        this.asientos = asientos;
        this.estado = estado;
        this.canalVenta = canalVenta;
        this.notas = notas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Integer getCantidadBoletos() {
        return cantidadBoletos;
    }

    public void setCantidadBoletos(Integer cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getAsientos() {
        return asientos;
    }

    public void setAsientos(String asientos) {
        this.asientos = asientos;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getCanalVenta() {
        return canalVenta;
    }

    public void setCanalVenta(String canalVenta) {
        this.canalVenta = canalVenta;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
}
