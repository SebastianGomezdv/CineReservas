package com.example.CINERESERVA.Modelos;

import com.example.CINERESERVA.Ayudas.Clasificacion;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "peliculas")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "titulo", nullable = false, unique = true, length = 50)
    private String titulo;

    @Column(name = "sinopsis", nullable = false, unique = false, length = 100)
    private String sinopsis;

    @Column(name = "duracionMin", nullable = false, unique = false)
    private Integer duracionMin;

    @Column(name = "director", nullable = false, unique = false, length = 40)
    private String director;

    @Column(name = "añoEstreno", nullable = false, unique = false)
    private LocalDate anioEstreno;

    @Enumerated(EnumType.STRING)
    @Column(name = "clasificacion", nullable = false, unique = false)
    private Clasificacion clasificacion;

    @Column(name = "idiomaOriginal", nullable = false, unique = false, length = 25)
    private String idiomaOriginal;

    @Column(name = "paisOrigen", nullable = false, unique = false, length = 25)
    private String paisOrigen;

    @Column(name = "ratingPromedio", nullable = false, unique = false)
    private Float ratingPromedio;

    @Column(name = "generoPrincipal", nullable = false, unique = false, length = 20)
    private String generoPrincipal;

    //RELACIONANDOME CON RESERVA
    @OneToMany(mappedBy = "pelicula")
    @JsonManagedReference(value = "relacionpeliculareserva")
    private List<Reserva> reservas;


    public Pelicula() {
    }

    public Pelicula(Integer id, String titulo, String sinopsis, Integer duracionMin, String director, LocalDate anioEstreno, Clasificacion clasificacion, String idiomaOriginal, String paisOrigen, Float ratingPromedio, String generoPrincipal) {
        this.id = id;
        this.titulo = titulo;
        this.sinopsis = sinopsis;
        this.duracionMin = duracionMin;
        this.director = director;
        this.anioEstreno = anioEstreno;
        this.clasificacion = clasificacion;
        this.idiomaOriginal = idiomaOriginal;
        this.paisOrigen = paisOrigen;
        this.ratingPromedio = ratingPromedio;
        this.generoPrincipal = generoPrincipal;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public Integer getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(Integer duracionMin) {
        this.duracionMin = duracionMin;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getAnioEstreno() {
        return anioEstreno;
    }

    public void setAnioEstreno(LocalDate anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public Clasificacion getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(Clasificacion clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getIdiomaOriginal() {
        return idiomaOriginal;
    }

    public void setIdiomaOriginal(String idiomaOriginal) {
        this.idiomaOriginal = idiomaOriginal;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public Float getRatingPromedio() {
        return ratingPromedio;
    }

    public void setRatingPromedio(Float ratingPromedio) {
        this.ratingPromedio = ratingPromedio;
    }

    public String getGeneroPrincipal() {
        return generoPrincipal;
    }

    public void setGeneroPrincipal(String generoPrincipal) {
        this.generoPrincipal = generoPrincipal;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
}