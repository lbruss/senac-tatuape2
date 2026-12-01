# BL-PDV — Dashboard, Indicadores de Estoque e Botão Sair

## 1. Criação do Dashboard na tela principal

Nesta etapa do projeto BL-PDV, vamos adicionar um **Dashboard** à tela principal (`Main.java`). Ele exibirá indicadores importantes sobre os produtos cadastrados no banco de dados.

O Dashboard terá três cards:

1. **Produtos:** quantidade total de produtos cadastrados.
2. **Estoque baixo:** quantidade de produtos cuja quantidade está abaixo ou igual ao estoque mínimo, desde que ainda exista alguma unidade.
3. **Sem estoque:** quantidade de produtos cuja quantidade é igual a zero.

Esses indicadores serão consultados diretamente no MySQL e apresentados na interface usando componentes Swing.

### 1.1. Criando o primeiro card — Produtos

No Eclipse, abra `Main.java` e acesse a aba **Design**.

1. Arraste um `JPanel` para a área branca da janela.
2. Desenhe um painel retangular para representar o card.
3. Na propriedade `variable`, coloque `panelCard1`.
4. Na propriedade `layout`, selecione `absolute`.
5. Dentro do painel, adicione os seguintes componentes:

| Componente | Configuração |
|---|---|
| `JLabel` | Ícone de produto, tamanho 32 × 32 e texto vazio |
| `JLabel` | Texto `Produtos`, com fonte Arial e tamanho adequado |
| `JLabel` | Texto inicial `0`, fonte Arial tamanho 24 e variável `lblDashQuantidade` |
| `JLabel` | Texto `Total de produtos cadastrados` |

No campo que exibirá o número, clique em **Convert field to local** para transformá-lo em um atributo da classe. Assim, será possível alterar seu texto pelo código Java.

**Por que usar uma variável no JLabel?**

Porque o número exibido não será fixo. Ele será atualizado conforme a quantidade de produtos existente no banco de dados.

### 1.2. Criando o segundo card — Estoque baixo

Copie o primeiro `JPanel` e cole uma segunda versão ao lado dele.

Altere os elementos para representar os produtos que precisam de reposição:

- Título: `Estoque baixo`.
- Ícone: alerta.
- Cor dos textos: amarelo ou outra cor de destaque.
- Número inicial: `0`.
- Descrição: `Produtos com estoque abaixo do mínimo`.

No JLabel que apresenta o número:

1. Clique em **Convert field to local**.
2. Defina a variável como `lblDashRepor`.

### 1.3. Criando o terceiro card — Sem estoque

Copie novamente o painel e coloque-o ao lado do segundo.

Configure os componentes:

- Título: `Sem Estoque`.
- Ícone: estoque zerado.
- Cor dos textos: vermelho.
- Número inicial: `0`.
- Descrição: `Produtos sem estoque`.

No JLabel que apresenta o número:

1. Clique em **Convert field to local**.
2. Defina a variável como `lblDashZerado`.

### Resultado esperado

A tela principal terá três indicadores visuais, cada um apresentando uma informação diferente sobre o estoque.

---

## 2. Criando o objeto ProdutoController na classe Main

Para consultar os dados do banco de dados, a classe `Main` precisa utilizar os métodos da classe `ProdutoController`.

No início da classe `Main`, junto aos atributos, declare:

```java
ProdutoController controllerProduto = new ProdutoController();
```

**Entendendo o código:**

- `ProdutoController`: tipo da variável, correspondente à classe responsável pelas operações relacionadas aos produtos.
- `controllerProduto`: nome do objeto que será utilizado para acessar os métodos da classe.
- `new ProdutoController()`: cria uma nova instância da classe.

Com esse objeto, a tela principal poderá chamar métodos como:

```java
controllerProduto.contarProdutos();
controllerProduto.contarEstoqueBaixo();
controllerProduto.contarEstoqueZerado();
```

**Importante:** o nome correto da palavra-chave Java é `new`, sempre em letras minúsculas. Java diferencia letras maiúsculas de minúsculas (*case-sensitive*).

---

## 3. Criando o método atualizarDashboard()

Ainda na classe `Main.java`, localize o construtor `Main()`.

Depois da chamada ao método `atualizarData();`, adicione:

```java
atualizarDashboard();
```

Essa chamada executará o método responsável por atualizar os números dos três cards.

Agora, antes da última chave `}` da classe `Main`, crie o método:

```java
// MÉTODO PARA ATUALIZAR O DASHBOARD
private void atualizarDashboard() {

    // CARD QUANTIDADE DE PRODUTOS
    int totalProdutos = controllerProduto.contarProdutos();
    lblDashQuantidade.setText(String.valueOf(totalProdutos));

    // CARD QUANTIDADE DE PRODUTOS - ESTOQUE BAIXO
    int estoqueBaixo = controllerProduto.contarEstoqueBaixo();
    lblDashRepor.setText(String.valueOf(estoqueBaixo));

    // CARD QUANTIDADE DE PRODUTOS - ESTOQUE ZERADO
    int estoqueZerado = controllerProduto.contarEstoqueZerado();
    lblDashZerado.setText(String.valueOf(estoqueZerado));
}
```

### 3.1. Entendendo o método

**Primeiro indicador:**

```java
int totalProdutos = controllerProduto.contarProdutos();
lblDashQuantidade.setText(String.valueOf(totalProdutos));
```

1. `int totalProdutos`: cria uma variável inteira para armazenar a quantidade total de produtos.
2. `controllerProduto.contarProdutos()`: chama o método do controller que consulta o banco de dados.
3. `lblDashQuantidade.setText(...)`: altera o texto do JLabel.
4. `String.valueOf(totalProdutos)`: converte o número inteiro em uma String, pois o método `setText()` recebe texto.

**Segundo indicador:**

```java
int estoqueBaixo = controllerProduto.contarEstoqueBaixo();
lblDashRepor.setText(String.valueOf(estoqueBaixo));
```

Consulta quantos produtos estão com estoque baixo e apresenta o resultado no card correspondente.

**Terceiro indicador:**

```java
int estoqueZerado = controllerProduto.contarEstoqueZerado();
lblDashZerado.setText(String.valueOf(estoqueZerado));
```

Consulta quantos produtos estão sem nenhuma unidade disponível e apresenta o resultado no terceiro card.

### 3.2. O que significa private?

A palavra-chave `private` determina que o método só pode ser acessado diretamente de dentro da própria classe.

Nesse caso, `atualizarDashboard()` é um método interno da classe `Main`, utilizado para atualizar os componentes da interface.

---

## 4. Criando os métodos de consulta na ProdutoController

Agora vamos acessar `ProdutoController.java`.

No final da classe, antes da última chave `}`, serão adicionados três métodos responsáveis por consultar as quantidades no banco de dados.

Esses métodos utilizam SQL e JDBC para executar as consultas.

### 4.1. Primeiro método — Contar todos os produtos

Adicione:

```java
// CARD QUANTIDADE TOTAL DE PRODUTOS
public int contarProdutos() {
    try {
        String sql = """
            SELECT COUNT(*) AS total
            FROM produtos
        """;

        Connection con = database.conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        int total = 0;

        if (rs.next()) {
            total = rs.getInt("total");
        }

        rs.close();
        stmt.close();
        con.close();

        return total;

    } catch (Exception e) {
        System.out.println("Erro ao contar produtos: " + e);
        return 0;
    }
}
```

**Entendendo a consulta SQL:**

```sql
SELECT COUNT(*) AS total
FROM produtos;
```

- `SELECT`: indica que será realizada uma consulta.
- `COUNT(*)`: conta quantas linhas existem no resultado.
- `AS total`: define o nome `total` para a coluna retornada.
- `FROM produtos`: informa que a consulta será realizada na tabela `produtos`.

O resultado será a quantidade total de registros da tabela.

**Entendendo o Java:**

```java
Connection con = database.conectar();
```

Cria uma conexão com o banco de dados utilizando a classe `Database`.

```java
PreparedStatement stmt = con.prepareStatement(sql);
```

Prepara a instrução SQL para execução.

```java
ResultSet rs = stmt.executeQuery();
```

Executa a consulta e armazena o resultado em um objeto `ResultSet`.

```java
int total = 0;
```

Cria uma variável inteira que começa com o valor zero.

```java
if (rs.next()) {
    total = rs.getInt("total");
}
```

- `rs.next()`: posiciona o cursor no primeiro resultado disponível.
- `rs.getInt("total")`: recupera o valor inteiro da coluna chamada `total`.

```java
return total;
```

Retorna a quantidade encontrada para quem chamou o método.

Se ocorrer algum erro, o `catch` apresenta a mensagem no console e retorna `0`.

**Observação importante:** como `COUNT(*)` retorna uma linha mesmo quando não existem produtos, o resultado será zero quando a tabela estiver vazia.

### 4.2. Segundo método — Contar produtos com estoque baixo

Adicione:

```java
// CARD QUANTIDADE DE PRODUTOS - ESTOQUE BAIXO
public int contarEstoqueBaixo() {
    try {
        String sql = """
            SELECT COUNT(*) AS total
            FROM produtos
            WHERE quantidade <= estoqueMinimo
            AND quantidade != 0
        """;

        Connection con = database.conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        int total = 0;

        if (rs.next()) {
            total = rs.getInt("total");
        }

        rs.close();
        stmt.close();
        con.close();

        return total;

    } catch (Exception e) {
        System.out.println("Erro ao contar produtos: " + e);
        return 0;
    }
}
```

**Entendendo a consulta SQL:**

```sql
SELECT COUNT(*) AS total
FROM produtos
WHERE quantidade <= estoqueMinimo
AND quantidade != 0;
```

Essa consulta conta os produtos que precisam de reposição.

- `WHERE`: estabelece uma condição para selecionar os registros.
- `quantidade <= estoqueMinimo`: seleciona produtos cuja quantidade atual é menor ou igual ao estoque mínimo.
- `AND`: exige que outra condição também seja verdadeira.
- `quantidade != 0`: exclui os produtos que estão completamente sem estoque.

**Exemplo prático:**

| Produto | Quantidade | Estoque mínimo | Resultado |
|---|---:|---:|---|
| Teclado | 3 | 5 | Estoque baixo |
| Mouse | 10 | 5 | Estoque normal |
| Monitor | 5 | 5 | Estoque baixo |
| Headset | 0 | 5 | Sem estoque |

Nesse exemplo, o método retornaria `2`, pois dois produtos possuem estoque maior que zero e quantidade menor ou igual ao mínimo.

**Por que utilizar `AND quantidade != 0`?**

Porque os produtos com quantidade zero devem aparecer somente no indicador de estoque zerado, evitando que sejam contabilizados também no card de estoque baixo.

### 4.3. Terceiro método — Contar produtos sem estoque

Adicione:

```java
// CARD QUANTIDADE DE PRODUTOS - ESTOQUE ZERADO
public int contarEstoqueZerado() {
    try {
        String sql = """
            SELECT COUNT(*) AS total
            FROM produtos
            WHERE quantidade = 0
        """;

        Connection con = database.conectar();
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        int total = 0;

        if (rs.next()) {
            total = rs.getInt("total");
        }

        rs.close();
        stmt.close();
        con.close();

        return total;

    } catch (Exception e) {
        System.out.println("Erro ao contar produtos: " + e);
        return 0;
    }
}
```

**Entendendo a consulta SQL:**

```sql
SELECT COUNT(*) AS total
FROM produtos
WHERE quantidade = 0;
```

A consulta conta todos os registros da tabela `produtos` cuja coluna `quantidade` possui exatamente o valor `0`.

O resultado será utilizado no card `Sem Estoque`.

### 4.4. Diferença entre os três métodos

| Método | O que conta |
|---|---|
| `contarProdutos()` | Todos os produtos cadastrados |
| `contarEstoqueBaixo()` | Produtos com quantidade menor ou igual ao mínimo, mas diferente de zero |
| `contarEstoqueZerado()` | Produtos cuja quantidade é igual a zero |

Os três métodos retornam um valor do tipo `int`, que será apresentado nos respectivos JLabels.

---

## 5. Criando o botão Sair

Agora vamos adicionar à interface um botão para encerrar o sistema.

No Eclipse, abra `Main.java` e acesse a aba **Design**.

### 5.1. Configurando o botão

1. Copie o botão `Produtos` e cole uma nova versão na área desejada do painel lateral.
2. Altere o texto para `Sair`.
3. Na propriedade `toolTipText`, escreva `Sair`.
4. Coloque um ícone de saída.
5. Na propriedade `variable`, defina `btnSair`.
6. Clique em **Convert field to local** para disponibilizar o componente como variável local, conforme a configuração utilizada na aula.

### 5.2. Programando o evento do botão

Dê dois cliques no botão `Sair` para abrir o evento `actionPerformed`.

Adicione:

```java
int resposta = JOptionPane.showConfirmDialog(
    null,
    "Deseja realmente sair do sistema?",
    "Confirmar saída",
    JOptionPane.YES_NO_OPTION
);

System.out.println(resposta);

if (resposta == JOptionPane.YES_OPTION) {
    System.exit(0);
}
```

Também será necessário importar a classe `JOptionPane` no início do arquivo:

```java
import javax.swing.JOptionPane;
```

### 5.3. Entendendo o código

**Exibindo a confirmação:**

```java
int resposta = JOptionPane.showConfirmDialog(
    null,
    "Deseja realmente sair do sistema?",
    "Confirmar saída",
    JOptionPane.YES_NO_OPTION
);
```

O método `showConfirmDialog()` apresenta uma janela de confirmação ao usuário.

Seus parâmetros são:

| Parâmetro | Função |
|---|---|
| `null` | Não define uma janela específica como referência para posicionamento |
| `"Deseja realmente sair do sistema?"` | Mensagem apresentada |
| `"Confirmar saída"` | Título da janela |
| `JOptionPane.YES_NO_OPTION` | Exibe as opções Sim e Não |

O resultado da escolha é armazenado na variável `resposta`.

**Verificando a escolha:**

```java
if (resposta == JOptionPane.YES_OPTION) {
    System.exit(0);
}
```

- `if`: verifica se uma condição é verdadeira.
- `JOptionPane.YES_OPTION`: representa a opção Sim.
- `System.exit(0)`: encerra a execução da aplicação.

Se o usuário selecionar **Sim**, o programa será encerrado.

Se selecionar **Não**, a condição será falsa e a aplicação continuará aberta.

**Observação:** o valor `0` também representa a opção Sim nesse diálogo, mas utilizar `JOptionPane.YES_OPTION` deixa o código mais claro e evita depender de um número fixo.

---

## 6. Conceitos importantes desta aula

### 6.1. Dashboard

Um Dashboard é uma área visual que apresenta informações importantes de um sistema por meio de indicadores, gráficos, tabelas ou cards.

No BL-PDV, ele permite visualizar rapidamente a situação do estoque sem precisar abrir a tela de produtos.

### 6.2. JLabel e setText()

O `JLabel` é um componente Swing utilizado para apresentar textos ou imagens na interface.

O método:

```java
lblDashQuantidade.setText("10");
```

Altera o texto exibido pelo componente.

Como os valores retornados pelo controller são inteiros, utilizamos:

```java
String.valueOf(totalProdutos);
```

para convertê-los em texto.

### 6.3. COUNT(*) no SQL

A função `COUNT(*)` retorna a quantidade de registros encontrados em uma consulta.

Exemplo:

```sql
SELECT COUNT(*)
FROM produtos;
```

Se a tabela possuir 15 registros, o resultado será `15`.

Quando combinada com `WHERE`, a função conta somente os registros que atendem à condição.

### 6.4. ResultSet

O `ResultSet` representa os dados retornados por uma consulta SQL executada pelo JDBC.

Exemplo:

```java
ResultSet rs = stmt.executeQuery();
```

Para acessar os registros, utilizamos:

```java
rs.next();
```

E para recuperar os valores:

```java
rs.getInt("total");
rs.getString("descricao");
rs.getDouble("precoVenda");
```

Cada método recupera o conteúdo da coluna indicada, convertendo-o para o tipo correspondente.

### 6.5. JOptionPane

`JOptionPane` é uma classe do Swing que permite apresentar janelas de diálogo, como mensagens informativas, alertas, erros e confirmações.

Neste projeto, foi utilizado `showConfirmDialog()` para confirmar a saída do sistema.

### 6.6. System.exit()

O comando:

```java
System.exit(0);
```

encerra a aplicação Java.

O número `0` indica encerramento normal. Outros valores podem ser utilizados para indicar situações de encerramento diferentes.

---

## 7. Observações importantes e correções no código

Durante a montagem dos métodos do Dashboard, alguns nomes e comandos precisam estar corretos para que as consultas funcionem.

**1. Nome da coluna de estoque mínimo**

O nome correto utilizado no projeto é:

```sql
estoqueMinimo
```

Não `estoqueMininmo`.

**2. Nome da coluna quantidade**

O nome correto é:

```sql
quantidade
```

Não `quantide`.

**3. Recuperação do resultado do COUNT(*)**

O correto é:

```java
total = rs.getInt("total");
```

Não:

```java
total = rs.getInt(total);
```

O método `getInt()` pode receber o nome da coluna ou seu índice numérico. Como a consulta definiu `AS total`, utilizamos o nome da coluna.

**4. Criação do objeto ProdutoController**

O correto é:

```java
ProdutoController controllerProduto = new ProdutoController();
```

Em Java, `new` deve ser escrito com letras minúsculas.

**5. Encerramento do programa**

É preferível utilizar:

```java
if (resposta == JOptionPane.YES_OPTION)
```

em vez de comparar diretamente com `0`, pois o código fica mais legível.

### Boa prática — Fechamento das conexões

Nos exemplos da aula, os objetos `ResultSet`, `PreparedStatement` e `Connection` são fechados manualmente:

```java
rs.close();
stmt.close();
con.close();
```

Isso é importante porque libera recursos utilizados pelo banco de dados.

Em projetos mais robustos, é recomendável utilizar `try-with-resources`, que fecha esses recursos automaticamente, inclusive quando ocorre uma exceção.

---

## 8. Testando o funcionamento do Dashboard

Depois de concluir as alterações, execute o projeto BL-PDV.

Faça os seguintes testes:

1. Verifique se a tela principal abre normalmente.
2. Confira se o indicador de produtos apresenta a quantidade total cadastrada.
3. Cadastre produtos com quantidades diferentes.
4. Configure alguns produtos com quantidade abaixo ou igual ao estoque mínimo.
5. Cadastre ou altere um produto para quantidade zero.
6. Execute novamente a aplicação e confira os três indicadores.
7. Clique no botão `Sair`.
8. Selecione `Não` e confira se o sistema continua aberto.
9. Clique novamente em `Sair` e selecione `Sim` para encerrar a aplicação.

**Observação sobre a atualização:** neste código, `atualizarDashboard()` é chamado durante a inicialização da tela principal. Portanto, os números são consultados quando o sistema abre. Se os produtos forem alterados enquanto a aplicação estiver aberta, será necessário chamar esse método novamente para atualizar os cards.

---

## Resumo Relâmpago — 10 linhas

1. O Dashboard apresenta informações importantes do sistema por meio de indicadores visuais.
2. O BL-PDV possui três cards: produtos cadastrados, estoque baixo e estoque zerado.
3. Os componentes `JLabel` exibem os números consultados no banco de dados.
4. O objeto `ProdutoController` permite acessar os métodos responsáveis pelas consultas.
5. O método `atualizarDashboard()` atualiza os valores apresentados nos três cards.
6. A função SQL `COUNT(*)` conta a quantidade de registros encontrados.
7. A cláusula `WHERE` filtra os registros de acordo com as condições estabelecidas.
8. O `ResultSet` permite recuperar os resultados retornados pelas consultas JDBC.
9. O `JOptionPane.showConfirmDialog()` apresenta uma janela para confirmar a saída.
10. O comando `System.exit(0)` encerra a aplicação Java quando o usuário confirma a saída.
