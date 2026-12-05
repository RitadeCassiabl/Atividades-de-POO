package Lista10.Questao01;

public class SeguroAutomotivo extends Seguro{

    public SeguroAutomotivo(String codigo, String nomeSegurado, float valorSegurado, float valorBase){
        super(codigo, nomeSegurado, valorSegurado, valorBase);
    }

    @Override
    public float calcularPremio() {
        return (float) (super.getValorBase() + super.getValorSegurado() * 0.03);
    }
}
