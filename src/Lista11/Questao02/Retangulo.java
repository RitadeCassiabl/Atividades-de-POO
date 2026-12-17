package Lista11.Questao02;

import Lista11.Questao01.ObjetoGeometrico;

public class Retangulo implements ObjetoGeometrico {

    private final float base;
    private final float altura;

    public Retangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public float calcularArea() {
        return this.base * this.altura;
    }

    public float calcularPerimetro(){
        return 2 * this.base + 2 * this.altura;
    }
}
