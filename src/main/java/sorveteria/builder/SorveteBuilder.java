package sorveteria.builder;

public class SorveteBuilder {

    private SorvetePersonalizado sorvete;

    public SorveteBuilder() {
        this.sorvete = new SorvetePersonalizado();
    }

    public SorvetePersonalizado build() {
        if (sorvete.getSaborBase() == null || sorvete.getSaborBase().equals("")) {
            throw new IllegalArgumentException("Sabor base inválido");
        }
        if (sorvete.getTamanho() == null) {
            throw new IllegalArgumentException("Tamanho inválido");
        }
        return this.sorvete;
    }

    public SorveteBuilder setTamanho(String tamanho) {
        this.sorvete.setTamanho(tamanho);
        return this;
    }

    public SorveteBuilder setSaborBase(String sabor) {
        this.sorvete.setSaborBase(sabor);
        return this;
    }

    public SorveteBuilder setCobertura(String cobertura) {
        this.sorvete.setCobertura(cobertura);
        return this;
    }

    public SorveteBuilder comGranulado() {
        this.sorvete.setGranulado(true);
        return this;
    }

    public SorveteBuilder comPaçoca() {
        this.sorvete.setPaçoca(true);
        return this;
    }

    public SorveteBuilder comCanudoWafer() {
        this.sorvete.setCanudoWafer(true);
        return this;
    }

    public SorveteBuilder emCasquinha() {
        this.sorvete.setTipoRecipiente("Casquinha");
        return this;
    }

    public SorveteBuilder emCopo() {
        this.sorvete.setTipoRecipiente("Copo");
        return this;
    }
}