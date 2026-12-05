package Lista10.Questao01;

abstract public class Seguro {
    private String codigo;
    private String nomeSegurado;
    private float valorSegurado;
    private float valorBase;

    public Seguro(String codigo, String nomeSegurado, float valorSegurado, float valorBase) {
        this.codigo = codigo;
        this.nomeSegurado = nomeSegurado;
        this.valorSegurado = valorSegurado;
        this.valorBase = valorBase;
    }

    public float calcularPremio() {
        return this.valorBase;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNomeSegurado() {
        return nomeSegurado;
    }

    public void setNomeSegurado(String nomeSegurado) {
        this.nomeSegurado = nomeSegurado;
    }

    public float getValorSegurado() {
        return valorSegurado;
    }

    public void setValorSegurado(float valorSegurado) {
        this.valorSegurado = valorSegurado;
    }

    public float getValorBase() {
        return valorBase;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }
}
