Markdown
# CalculadoraIMC

Projeto em Java desenvolvido no **Curso Java Completo** do Professor Arnaldo Souza.

- **Curso**: [Curso de Java para Iniciantes com Projetos](https://www.udemy.com/course/curso-de-java-para-iniciantes-com-projetos/?couponCode=26BBPPLO2MX)
- **Professor**: [Arnaldo Gonçalves de Sousa](https://www.udemy.com/user/arnaldo-goncalves-de-sousa/)

---

## Sobre o Projeto

Este é o **primeiro projeto** proposto pelo professor.  
Foi desenvolvido **antes** de assistir à aula correspondente.

### Decisões técnicas

- Não separei o código em pacotes por se tratar de poucos arquivos.
- Separei as **regras de negócio** da **camada de visualização**.
- Implementei tratamento de erros com mensagens claras, orientando o usuário sobre como digitar as informações corretamente.
- Utilizei recursos de IA para definir a identidade visual do projeto (`style.css`).

### Melhorias após análise e sugestões do professor

- Aceitação de **vírgula e ponto** como separador decimal para peso e altura.
- Tratamento explícito de `NumberFormatException` para entradas numéricas inválidas.

---

## Estrutura do Projeto

.
├── CalculadoraIMC.java      # Classe principal
├── IMC.java                 # Lógica de cálculo e classificação do IMC
├── IMCView.java             # Interface com o usuário (JavaFX)
├── style.css                # Estilos (identidade visual)
├── README.md
└── .gitignore

## Tabela de Classificação de IMC

| IMC (kg/m²)     | Classificação                  |
|:----------------|:-------------------------------|
| Abaixo de 17    | Muito abaixo do peso           |
| 17 – 18,49      | Abaixo do peso                 |
| 18,5 – 24,99    | Peso normal                    |
| 25 – 29,99      | Acima do peso                  |
| 30 – 34,99      | Obesidade grau I               |
| 35 – 39,99      | Obesidade grau II (severa)     |
| Acima de 40     | Obesidade grau III (mórbida)   |

Obs.: IMC é uma ferramenta de triagem e não um diagnóstico definitivo da
composição corporal ou da saúde de um indivíduo, consulte um profissional
de saúde.

---

## Pré-requisitos

- Java JDK 11 ou superior
- **JavaFX** (necessário para a interface gráfica)

---

## Como executar

1. Compile o projeto:

```bash
javac --module-path /caminho/para/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml *.java