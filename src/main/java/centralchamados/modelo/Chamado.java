package centralchamados.modelo;

import centralchamados.ciclo.EstadoAberto;
import centralchamados.ciclo.EstadoChamado;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

@SuppressWarnings("deprecation")
public class Chamado extends Observable implements Cloneable {

    private int id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private String categoria;
    private Usuario solicitante;
    private Usuario atendente;
    private EstadoChamado estado;
    private LocalDateTime dataAbertura;
    private TipoChamado tipo;
    private List<EstadoChamado> memento = new ArrayList<EstadoChamado>();

    public Chamado() {
        this.id = 0;
        this.titulo = "";
        this.prioridade = Prioridade.MEDIA;
        this.dataAbertura = LocalDateTime.now();
        this.estado = EstadoAberto.getInstance();
        this.memento.add(this.estado);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Usuario getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Usuario solicitante) {
        this.solicitante = solicitante;
    }

    public Usuario getAtendente() {
        return atendente;
    }

    public void setAtendente(Usuario atendente) {
        this.atendente = atendente;
    }

    public EstadoChamado getEstado() {
        return estado;
    }

    public void setEstado(EstadoChamado estado) {
        this.estado = estado;
        this.memento.add(this.estado);
        setChanged();
        notifyObservers();
    }

    public void restauraEstado(int indice) {
        if (indice < 0 || indice > this.memento.size() - 1) {
            throw new IllegalArgumentException("Índice inválido");
        }
        this.estado = this.memento.get(indice);
        setChanged();
        notifyObservers();
    }

    public List<EstadoChamado> getEstados() {
        return this.memento;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public TipoChamado getTipo() {
        return tipo;
    }

    public void setTipo(TipoChamado tipo) {
        this.tipo = tipo;
    }

    @Override
    public Chamado clone() throws CloneNotSupportedException {
        Chamado chamadoClone = (Chamado) super.clone();
        chamadoClone.memento = new ArrayList<EstadoChamado>(this.memento);
        if (chamadoClone.solicitante != null) {
            chamadoClone.solicitante = chamadoClone.solicitante.clone();
        }
        if (chamadoClone.atendente != null) {
            chamadoClone.atendente = chamadoClone.atendente.clone();
        }
        return chamadoClone;
    }

}
