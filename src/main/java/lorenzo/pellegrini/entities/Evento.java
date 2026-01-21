package lorenzo.pellegrini.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String titolo;

    private String descrizione;

    @Enumerated(EnumType.STRING)
    private TipoEvento tipoevento;
    private int numeromaxpartecipanti;
    private LocalDate dataevento;

    public Evento(long id, LocalDate dataevento, String descrizione, int numeromaxpartecipanti, TipoEvento tipoevento, String titolo) {
        this.id = id;
        this.dataevento = dataevento;
        this.descrizione = descrizione;
        this.numeromaxpartecipanti = numeromaxpartecipanti;
        this.tipoevento = tipoevento;
        this.titolo = titolo;
    }

    public Evento() {
        
    }

    public LocalDate getDataevento() {
        return dataevento;
    }

    public void setDataevento(LocalDate dataevento) {
        this.dataevento = dataevento;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getNumeromaxpartecipanti() {
        return numeromaxpartecipanti;
    }

    public void setNumeromaxpartecipanti(int numeromaxpartecipanti) {
        this.numeromaxpartecipanti = numeromaxpartecipanti;
    }

    public TipoEvento getTipoevento() {
        return tipoevento;
    }

    public void setTipoevento(TipoEvento tipoevento) {
        this.tipoevento = tipoevento;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
}
