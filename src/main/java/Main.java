/**
 * Programa principal para demonstrar o uso do padrão Singleton.
 * Este programa verifica se apenas uma instância da classe ConfiguracaoSistema é criada.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Demonstração do Padrão Singleton ===\n");
        
        // Obter primeira referência da instância Singleton
        System.out.println("1. Obtendo primeira referência da instância Singleton:");
        ConfiguracaoSistema singleton1 = ConfiguracaoSistema.getInstance();
        System.out.println("   " + singleton1.getIdentificacaoInstancia());
        System.out.println();
        
        // Obter segunda referência da instância Singleton
        System.out.println("2. Obtendo segunda referência da instância Singleton:");
        ConfiguracaoSistema singleton2 = ConfiguracaoSistema.getInstance();
        System.out.println("   " + singleton2.getIdentificacaoInstancia());
        System.out.println();
        
        // Verificar se as referências são iguais
        System.out.println("3. Verificando se as referências são iguais:");
        if (singleton1 == singleton2) {
            System.out.println("   ✓ As referências singleton1 e singleton2 são IGUAIS!");
            System.out.println("   ✓ Isso confirma que apenas uma instância foi criada.");
        } else {
            System.out.println("   ✗ As referências são diferentes - ERRO no padrão Singleton!");
        }
        System.out.println();
        
        // Demonstrar uso prático do Singleton
        System.out.println("4. Demonstração de uso prático:");
        singleton1.exibirConfiguracoes();
        
        // Modificar configurações através de uma referência
        System.out.println("5. Modificando configurações:");
        singleton1.setNomeSistema("Sistema Singleton Atualizado");
        singleton1.setVersao("2.0.0");
        singleton1.setModoDebug(true);
        
        // Exibir configurações através da outra referência
        System.out.println("6. Exibindo configurações através da segunda referência:");
        singleton2.exibirConfiguracoes();
        
        // Verificar se as mudanças são refletidas em ambas as referências
        System.out.println("7. Verificando se as mudanças são refletidas em ambas as referências:");
        if (singleton1.getNomeSistema().equals(singleton2.getNomeSistema()) &&
            singleton1.getVersao().equals(singleton2.getVersao()) &&
            singleton1.isModoDebug() == singleton2.isModoDebug()) {
            System.out.println("   ✓ As configurações são idênticas em ambas as referências!");
            System.out.println("   ✓ Isso confirma que ambas apontam para a mesma instância.");
        } else {
            System.out.println("   ✗ As configurações são diferentes - ERRO!");
        }
        
        System.out.println("\n=== Demonstração Concluída ===");
        System.out.println("O padrão Singleton foi implementado com sucesso!");
        System.out.println("- Apenas uma instância foi criada durante toda a execução");
        System.out.println("- Todas as referências apontam para a mesma instância");
        System.out.println("- As modificações são refletidas em todas as referências");
    }
}
