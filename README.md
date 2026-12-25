# 🚀 Fundamentos do Kotlin

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Java](https://img.shields.io/badge/Java-JVM-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em%20estudo-blue?style=for-the-badge)

## 📖 Sobre o projeto

Este repositório tem como objetivo explorar os fundamentos da linguagem Kotlin, desde sua sintaxe básica até seu funcionamento no ecossistema Java e na Java Virtual Machine (JVM).

A proposta é consolidar conhecimentos teóricos e práticos por meio de exemplos de código e documentação técnica.

## 📑 Sumário

- [Conhecendo o Kotlin](#-conhecendo-o-kotlin)
- [Processo de compilação](#-kotlin-build-process)
- [Interoperabilidade](#-kotlinjava-build-process)
- [JDK, JRE e JVM](#-jdk-jre-e-jvm)
- [Primeiro programa](#-primeiro-programa)
- [Roadmap](#-roadmap-de-estudos)
- [Referências](#-referências)

## 💜 Conhecendo o Kotlin

Kotlin é uma linguagem de programação de tipagem estática desenvolvida pela JetBrains. Entre suas principais características estão:

- Sintaxe concisa e expressiva.
- Segurança contra referências nulas (Null Safety).
- Inferência de tipos.
- Interoperabilidade com Java.
- Suporte à programação orientada a objetos e funcional.
- Suporte a múltiplas plataformas.

Neste projeto, o foco é o **Kotlin/JVM**.

## ⚙️ Kotlin Build Process

Assim como Java, Kotlin pode ser compilado para bytecode compatível com a JVM.

| Etapa | Descrição |
|---|---|
| `.kt` | Arquivo contendo o código-fonte Kotlin. |
| Kotlin Compiler | Analisa e compila o código-fonte para bytecode JVM. |
| `.class` | Arquivo contendo bytecode compatível com a JVM. |
| `.jar` | Arquivo que pode agrupar classes, recursos e metadados. |
| JRE | Ambiente que fornece os componentes necessários à execução Java. |

> O empacotamento em JAR é opcional. A JVM também pode carregar arquivos `.class` diretamente, desde que estejam disponíveis no classpath.

## 🔄 Kotlin/Java Build Process

Kotlin e Java possuem compiladores diferentes, mas, quando destinados à JVM, produzem bytecode compatível com o mesmo ambiente de execução.

| Característica | Kotlin/JVM | Java |
|---|---|---|
| Código-fonte | `.kt` | `.java` |
| Compilador | `kotlinc` | `javac` |
| Resultado | Bytecode JVM | Bytecode JVM |
| Extensão compilada | `.class` | `.class` |
| Ambiente de execução | JVM | JVM |

Essa compatibilidade permite utilizar bibliotecas Java em Kotlin, chamar código Kotlin a partir de Java e manter ambas as linguagens no mesmo projeto. Classes das duas linguagens também podem ser empacotadas em um único JAR.

## ☕ JDK, JRE e JVM

| Componente | Responsabilidade |
|---|---|
| JDK | Fornece ferramentas de desenvolvimento e componentes de execução. |
| JRE | Representa o ambiente necessário para executar aplicações Java. |
| JVM | Carrega e executa bytecode, gerencia memória e realiza otimizações em tempo de execução. |

A JVM pode interpretar bytecode e compilar trechos para código de máquina durante a execução por meio do JIT (Just-In-Time Compiler).

> O diagrama representa a relação conceitual entre os componentes. Nas distribuições modernas do Java, o JRE nem sempre é distribuído separadamente.

## 📚 Roadmap de estudos

- [X] Introdução ao Kotlin e à JVM
- [X] Processo de compilação e bytecode
- [X] Variáveis (`val` e `var`)
- [X] Tipos de dados e operadores
- [X] Estruturas condicionais (`if` e `when`)
- [ ] Estruturas de repetição
- [ ] Funções e expressões lambda
- [ ] Null Safety
- [ ] Classes, objetos e construtores
- [ ] Herança, interfaces e polimorfismo
- [ ] Data classes e enum classes
- [ ] Collections (`List`, `Set` e `Map`)
- [ ] Extension functions
- [ ] Tratamento de exceções
- [ ] Generics
- [ ] Introdução a coroutines
- [ ] Interoperabilidade com Java

## 🔗 Referências

- [Documentação oficial do Kotlin](https://kotlinlang.org/docs/home.html)
- [Kotlin e Java — interoperabilidade](https://kotlinlang.org/docs/java-interop.html)
- [Compilador Kotlin via linha de comando](https://kotlinlang.org/docs/command-line.html)
- [Java Virtual Machine Specification](https://docs.oracle.com/javase/specs/)

---

**Kotlin Fundamentals** — Aprendizado contínuo, da sintaxe ao funcionamento da JVM.
