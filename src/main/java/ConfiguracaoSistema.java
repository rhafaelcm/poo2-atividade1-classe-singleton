/**
 * Classe Singleton para gerenciar configurações do sistema.
 * Garante que apenas uma instância desta classe seja criada durante toda a execução do programa.
 */
public class ConfiguracaoSistema {
    
    // Campo estático privado para armazenar a única instância
    private static ConfiguracaoSistema instancia;
    
    // Configurações do sistema
    private String nomeSistema;
    private String versao;
    private boolean modoDebug;
    
    /**
     * Construtor privado para impedir a criação de instâncias externas.
     * Apenas a própria classe pode criar instâncias.
     */
    private ConfiguracaoSistema() {
        System.out.println("Instância Singleton criada!");
        
        // Inicializar configurações padrão
        this.nomeSistema = "Sistema de Configuração";
        this.versao = "1.0.0";
        this.modoDebug = false;
    }
    
    /**
     * Método estático público para acessar a instância única.
     * Se a instância ainda não existir, ela será criada.
     * 
     * @return A única instância da classe ConfiguracaoSistema
     */
    public static ConfiguracaoSistema getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }
    
    // Métodos para demonstrar funcionalidade do Singleton
    
    public String getNomeSistema() {
        return nomeSistema;
    }
    
    public void setNomeSistema(String nomeSistema) {
        this.nomeSistema = nomeSistema;
    }
    
    public String getVersao() {
        return versao;
    }
    
    public void setVersao(String versao) {
        this.versao = versao;
    }
    
    public boolean isModoDebug() {
        return modoDebug;
    }
    
    public void setModoDebug(boolean modoDebug) {
        this.modoDebug = modoDebug;
    }
    
    /**
     * Exibe as configurações atuais do sistema.
     */
    public void exibirConfiguracoes() {
        System.out.println("=== Configurações do Sistema ===");
        System.out.println("Nome: " + nomeSistema);
        System.out.println("Versão: " + versao);
        System.out.println("Modo Debug: " + (modoDebug ? "Ativado" : "Desativado"));
        System.out.println("================================");
    }
    
    /**
     * Método para demonstrar que é a mesma instância.
     * 
     * @return String identificando a instância
     */
    public String getIdentificacaoInstancia() {
        return "Instância ID: " + System.identityHashCode(this);
    }
}
