# Teste Prático Iniflex - Lucas Pontes Soares

Vaga: Desenvolvedor de Software Júnior - Área: Contábil/Fiscal

## 🪪 Sobre Mim

Sou **Lucas Pontes Soares**, **Desenvolvedor Full-Stack Júnior** com quase **2 anos de experiência** em **Node.JS**, **React.JS** e gerenciamento de bancos de dados **SQL**.

Habilidade em automação de processos e desenvolvimento de agentes de **IA**.

Com o objetivo em especializar em **Back-end**, busco posição profissional focado em entregar soluções robustas, otimizar processos e contribuir ativamente para o sucesso da equipe.

### 📞 Contato

- 📞 Celular: (14) 98219-7061
- ✉️ Email: <lucasps.dev@outlook.com>
- 👨‍💼 Linkedin: https://www.linkedin.com/in/lucas-pontes-soares/
- 📚 Portfolio: https://lucas-pontes-soares.github.io/portfolio/

## 🛠️ Tecnologias e Ferramentas
- **Linguagem:** Java 25.0.2
- **IDE:** NetBeans 25
- **Principais Bibliotecas:** 
  - `java.time`: Para manipulação moderna de datas (`LocalDate`).
  - `java.math.BigDecimal`: Para garantir precisão em cálculos financeiros.
  - `java.util`: Para coleções (`List`, `Map`, `HashMap`) e ordenação (`Comparator`).
- **Localização Codigos:**
  - Os códigos dos arquivos `.java` estão dentro de:
  - `TestePratico-Iniflex-LucasPontesSoares\src\testepratico\iniflex\lucaspontessoares`

## 📖 Sobre o meu Teste

- Exportei o projeto **TestePratico-Iniflex-LucasPonteSoares** para o git
- Desenvolvi as 3 classes: **Funcionario, Pessoa, Principal** (main).
- Programei as logicas de cada requisito, e imprimi os resultados no **System.out.println**
- Mantive tudo em **português**, nomes de arquivos, variáveis, funcões, pois na descrição do teste estava em português (as classes e atributos). **Então mantive o padrão**.
- Criei os **3 arquivos no mesmo pacote**, como é um projeto pequeno, não separei por exemplo por "models, utils", etc.
- Deixei **comentários no codigo** falando sobre pensamentos que tive durante, vou reescrever aqui:

**Quando remove o João**: 
"O ideial aqui, era ter nos funcionarios o ID, para remover apenas 1.
Pois se eu fizer assim, ele remove todos os João.
Se realmente for remover pelo nome, não pelo ID como falei. Poderia fazer um lowerCase, tirar acento, para não ter problema"

**Quando aumenta o salário**:
"Aqui eu poderia formatar para 2 casas decimais na hora de exibir, com: setScale(2, RoundingMode.HALF_UP) 
Mas como é dinheiro, achei melhor mostrar literalmente tudo"

- Também pensei sobre o salario ser um inteiro, e armazenar o valor em centavos. Por exemplo R$ 100,25 eu armazenaria 10025, e para saber o valor, basta dividir por 100. Já trablahei vários meios de pagamento e eles utilizam dessa maneira. Porém mantive o BigDecimal mesmo.

## 🚀 Como Executar o Projeto
1. Clone o repositório.
2. Abra o projeto em sua IDE (preferencialmente NetBeans).
3. Execute a classe `Principal.java`.
4. Os resultados de todos os requisitos (3.1 ao 3.12) serão exibidos sequencialmente no console.