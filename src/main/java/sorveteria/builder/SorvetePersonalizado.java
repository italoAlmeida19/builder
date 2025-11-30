package sorveteria.builder;

public class SorvetePersonalizado {

    private String tamanho; // P, M, G
    private String saborBase;
    private String cobertura;
    private boolean granulado;
    private boolean paçoca;
    private boolean canudoWafer;
    private String tipoRecipiente; // Copo ou Casquinha

    public SorvetePersonalizado() {
        this.tamanho = "M"; // Valor padrão
        this.tipoRecipiente = "Copo"; // Valor padrão
    }

    public String getTamanho() { return tamanho; }
    public void setTamanho(String tamanho) { this.tamanho = tamanho; }

    public String getSaborBase() { return saborBase; }
    public void setSaborBase(String saborBase) { this.saborBase = saborBase; }

    public String getCobertura() { return cobertura; }
    public void setCobertura(String cobertura) { this.cobertura = cobertura; }

    public boolean isGranulado() { return granulado; }
    public void setGranulado(boolean granulado) { this.granulado = granulado; }

    public boolean isPaçoca() { return paçoca; }
    public void setPaçoca(boolean paçoca) { this.paçoca = paçoca; }

    public boolean isCanudoWafer() { return canudoWafer; }
    public void setCanudoWafer(boolean canudoWafer) { this.canudoWafer = canudoWafer; }

    public String getTipoRecipiente() { return tipoRecipiente; }
    public void setTipoRecipiente(String tipoRecipiente) { this.tipoRecipiente = tipoRecipiente; }
}