# Lab - Padrões de Projeto Java (GoF)

Este projeto demonstra a implementação de padrões de projeto clássicos do Gang of Four (GoF) em Java, focando em padrões **Singleton** e **Facade**.

## 📋 Padrões Implementados

### 1. Singleton Pattern

O padrão Singleton garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela.

#### 1.1 SingletonLazy.java

**Implementação: Lazy Initialization (Inicialização Preguiçosa)**

**Características:**

- ✅ **Economia de memória**: A instância só é criada quando necessária
- ✅ **Inicialização sob demanda**: Criação apenas no primeiro acesso
- ⚠️ **Thread-safety**: Não é thread-safe por padrão
- 🎯 **Uso recomendado**: Aplicações single-thread ou quando thread-safety não é crítica

**Métodos:**

- `getInstancia()`: Retorna a única instância da classe, criando-a se necessário
- Construtor privado: Impede a criação de instâncias externas

#### 1.2 SingletonLazyHolder.java

**Implementação: Lazy Holder Idiom (Inicialização com Holder)**

**Características:**

- ✅ **Thread-safe**: Garantido pela JVM durante o carregamento da classe
- ✅ **Performance**: Sem overhead de sincronização
- ✅ **Lazy loading**: Instância criada apenas quando `getInstancia()` é chamado
- 🎯 **Uso recomendado**: Aplicações multi-thread que precisam de performance

**Métodos:**

- `getInstancia()`: Retorna a única instância, utilizando o holder interno
- Classe interna `InstanceHolder`: Responsável por manter a instância
- Construtor privado: Impede instanciação externa

### 2. Facade Pattern

O padrão Facade fornece uma interface simplificada para um conjunto complexo de subsistemas.

#### 2.1 Facade.java

**Implementação: Interface simplificada para subsistemas**

**Características:**

- ✅ **Simplicidade**: Uma única operação coordena múltiplos subsistemas
- ✅ **Desacoplamento**: Cliente não conhece a complexidade interna
- ✅ **Reutilização**: Operação comum encapsulada em um método
- 🎯 **Uso recomendado**: Quando há necessidade de simplificar interações complexas

**Funcionalidade:**

- **migrarCliente()**: Coordena a migração de um cliente entre sistemas
  1. Consulta dados de localização via `CepApi`
  2. Recupera cidade e estado baseado no CEP
  3. Grava todas as informações no sistema CRM

**Subsistemas Coordenados:**

- **CepApi**: Serviço de consulta de CEP (Singleton Eager)
- **CrmService**: Serviço de gerenciamento de clientes

## 🏗️ Estrutura do Projeto

```
src/
├── one/
│   ├── SingletonEager.java          # Singleton com inicialização imediata
│   └── digitalinnovation/
│       └── gof/
│           ├── Facade.java           # Padrão Facade
│           ├── SingletonLazy.java    # Singleton com lazy loading
│           ├── SingletonLazyHolder.java # Singleton thread-safe
│           ├── subsistema1/
│           │   └── crm/
│           │       └── CrmService.java    # Subsistema CRM
│           └── subsistema2/
│               └── cep/
│                   └── CepApi.java        # Subsistema CEP
└── App.java                         # Classe principal
```

## 🚀 Como Executar

**Compilar o projeto:**

```bash
javac -cp src src/App.java
```

**Executar a aplicação:**

```bash
java -cp src App
```

## 📚 Conceitos Demonstrados

### Vantagens dos Padrões Singleton:

- **Controle de instanciação**: Garante uma única instância
- **Acesso global**: Ponto único de acesso em toda a aplicação
- **Economia de recursos**: Evita criação desnecessária de objetos

### Vantagens do Padrão Facade:

- **Redução de complexidade**: Interface simples para operações complexas
- **Melhora da manutenibilidade**: Centraliza lógica de coordenação
- **Flexibilidade**: Facilita mudanças nos subsistemas

## 🎯 Casos de Uso Práticos

### Singleton:

- Conexões com banco de dados
- Configurações da aplicação
- Cache de dados
- Logs do sistema

### Facade:

- APIs de integração
- Operações de negócio complexas
- Simplificação de bibliotecas externas
- Coordenação entre microsserviços

## 📖 Referências

- **Gang of Four**: "Design Patterns: Elements of Reusable Object-Oriented Software"
- **Padrões GoF**: Catálogo clássico de padrões de projeto
- **Java Design Patterns**: Implementações específicas para Java

---

**Desenvolvido como parte do bootcamp Santander Backend com Java da DIO** 🚀
