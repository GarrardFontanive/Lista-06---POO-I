public class PintarCubo {
    public static final double CAPACIDADE_LATA = 18;
    public static final double TIPO1 = 101.90;
    public static final double TIPO2 = 212.45;
    public static final double TIPO3 = 345.56;

    private double lado;
    private double rendimento;
    private int tipoTinta;

    public PintarCubo(double lado, double rendimento, int tipoTinta) {
        setLado(lado);
        setRendimento(rendimento);
        setTipoTinta(tipoTinta);
    }

    public void setLado(double lado) {
        this.lado = lado > 0 ? lado : 1;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento > 0 ? rendimento : 1;
    }

    public void setTipoTinta(int tipoTinta) {
        this.tipoTinta = (tipoTinta >= 1 && tipoTinta <= 3) ? tipoTinta : 1;
    }

    public double getAreaBase() {
        return lado * lado;
    }

    public double getAreaTotal() {
        return 6 * getAreaBase();
    }

    public double getVolume() {
        return Math.pow(lado, 3);
    }

    public double getDiagonal() {
        return lado * Math.sqrt(3);
    }

    public double getLitrosTinta() {
        return getAreaTotal() / rendimento;
    }

    public double getLatasTinta() {
        return Math.ceil(getLitrosTinta() / CAPACIDADE_LATA);
    }

    public double getPrecoLata() {
        if (tipoTinta == 1) return TIPO1;
        if (tipoTinta == 2) return TIPO2;
        return TIPO3;
    }

    public double getValorTotal() {
        return getLatasTinta() * getPrecoLata();
    }

    public String toString() {
        return "a : " + lado +
                "\nRendimento : " + rendimento +
                "\nTipo de Tinta : " + tipoTinta +
                "\n------------------" +
                "\nArea da Base : " + getAreaBase() +
                "\nArea Total : " + getAreaTotal() +
                "\nVolume : " + getVolume() +
                "\nDiagonal do Cubo : " + getDiagonal() +
                "\nLitros de Tinta: " + getLitrosTinta() +
                "\nLatas de Tinta: " + getLatasTinta() +
                "\nValor Total: " + getValorTotal();
    }
}
