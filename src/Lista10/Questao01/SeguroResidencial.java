package Lista10.Questao01;

public class SeguroResidencial extends Seguro{

    public SeguroResidencial(String codigo, String nomeSegurado, float valorSegurado, float valorBase){
        super(codigo, nomeSegurado, valorSegurado, valorBase);
    }

    @Override
    public float calcularPremio() {
        return (float) (super.getValorBase() + super.getValorSegurado() * 0.01);
    }
}
