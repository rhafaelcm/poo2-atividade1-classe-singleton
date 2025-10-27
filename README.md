# Atividade 3 - Padrão Singleton

## Relatório de Aula Prática - Programação Orientada a Objetos II

**Aluno:** RHAFAEL DA COSTA MARTINS – RA: 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

**Unidade:** U3 - Padrões de projeto, ferramentas e métodos ágeis  
**Aula:** A2 - Padrões de projetos em orientação a objetos

## 📋 Descrição

Este projeto implementa o padrão de projeto Singleton em Java, demonstrando como garantir que apenas uma instância de uma classe seja criada durante toda a execução do programa. O projeto utiliza uma classe `ConfiguracaoSistema` que gerencia configurações do sistema de forma centralizada.

**Características implementadas:**
- **Construtor privado**: Impede a criação de instâncias externas
- **Campo estático**: Armazena a única instância da classe
- **Método getInstance()**: Fornece acesso controlado à instância única
- **Demonstração prática**: Programa que verifica o funcionamento do padrão

## 🎯 Objetivos

Implementar o padrão de projeto Singleton com os seguintes objetivos:

1. **Criar uma classe Singleton** com construtor privado
2. **Implementar método estático** para retornar a instância única
3. **Garantir criação única** de instância durante a execução
4. **Demonstrar uso prático** do Singleton em um cenário real
5. **Verificar funcionamento** através de comparação de referências

## 🏗️ Estrutura do Projeto

```
atividade3/
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
└── src/
    └── main/
        └── java/
            ├── ConfiguracaoSistema.java (classe Singleton)
            └── Main.java (programa de demonstração)
```

## 🔧 Tecnologias Utilizadas

- **Java** 11+
- **Gradle** 7.2
- **Padrão Singleton** (Design Pattern)

## 📦 Pré-requisitos

- JDK 11 ou superior instalado
- Gradle 7.2 instalado (opcional, para build automatizado)

## 🚀 Como Executar

### Opção 1: Usando Gradle

```bash
gradle run
```

### Opção 2: Compilação Manual

```bash
# Navegar até o diretório fonte
cd src/main/java

# Compilar
javac *.java

# Executar
java Main
```

## ✅ Checklist de Implementação

- [x] Criar uma classe Singleton com construtor privado
- [x] Implementar campo estático para armazenar a instância única
- [x] Criar método estático público `getInstance()` para acessar a instância
- [x] Garantir que apenas uma instância seja criada durante a execução
- [x] Implementar programa de demonstração que verifica o padrão
- [x] Comparar referências para confirmar que são iguais
- [x] Demonstrar uso prático do Singleton com configurações de sistema

## 📊 Resultados Esperados

- [x] A mensagem "Instância Singleton criada!" é exibida apenas uma vez
- [x] As referências `singleton1` e `singleton2` são iguais (mesmo objeto)
- [x] Modificações feitas através de uma referência são refletidas na outra
- [x] O programa demonstra que apenas uma instância existe durante toda a execução
- [x] As configurações do sistema são gerenciadas centralmente

## 📝 Procedimentos Implementados

1. ✅ Configurado projeto Java com Gradle 7.2
2. ✅ Criada classe `ConfiguracaoSistema` seguindo o padrão Singleton
3. ✅ Implementado construtor privado que impede criação externa de instâncias
4. ✅ Adicionado campo estático privado para armazenar a instância única
5. ✅ Criado método público estático `getInstance()` para acesso controlado
6. ✅ Implementado programa `Main` que demonstra o funcionamento do padrão
7. ✅ Verificado que as referências apontam para a mesma instância
8. ✅ Demonstrado uso prático com gerenciamento de configurações de sistema

## 🔍 Cenário Prático Implementado

O projeto implementa um gerenciador de configurações de sistema usando o padrão Singleton. Este cenário é ideal porque:

- **Configurações são globais**: Apenas uma instância deve existir
- **Acesso centralizado**: Todas as partes do sistema acessam as mesmas configurações
- **Consistência**: Modificações são refletidas em todo o sistema
- **Eficiência**: Evita múltiplas instâncias desnecessárias

## 📋 Saída do Programa

```
=== Demonstração do Padrão Singleton ===

1. Obtendo primeira referência da instância Singleton:
Instância Singleton criada!
   Instância ID: 123456789

2. Obtendo segunda referência da instância Singleton:
   Instância ID: 123456789

3. Verificando se as referências são iguais:
   ✓ As referências singleton1 e singleton2 são IGUAIS!
   ✓ Isso confirma que apenas uma instância foi criada.

4. Demonstração de uso prático:
=== Configurações do Sistema ===
Nome: Sistema de Configuração
Versão: 1.0.0
Modo Debug: Desativado
================================

5. Modificando configurações:
6. Exibindo configurações através da segunda referência:
=== Configurações do Sistema ===
Nome: Sistema Singleton Atualizado
Versão: 2.0.0
Modo Debug: Ativado
================================

7. Verificando se as mudanças são refletidas em ambas as referências:
   ✓ As configurações são idênticas em ambas as referências!
   ✓ Isso confirma que ambas apontam para a mesma instância.

=== Demonstração Concluída ===
O padrão Singleton foi implementado com sucesso!
- Apenas uma instância foi criada durante toda a execução
- Todas as referências apontam para a mesma instância
- As modificações são refletidas em todas as referências
```

## 👤 Autoria

**Aluno:** RHAFAEL DA COSTA MARTINS  
**RA:** 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Disciplina:** Programação Orientada a Objetos II  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

Desenvolvido como parte das atividades acadêmicas da disciplina de Programação Orientada a Objetos II.

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para fins educacionais.
