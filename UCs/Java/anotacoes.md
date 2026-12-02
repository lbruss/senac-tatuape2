# BL-PDV — Cadastro de Clientes (Última Etapa do Projeto)

## 1. Objetivo da etapa

Nesta última etapa do projeto **BL-PDV**, será desenvolvida a janela de cadastro de clientes, utilizando como referência a janela de fornecedores (`frmFornecedor`).

A ideia é reaproveitar a estrutura e a lógica já utilizadas no cadastro de fornecedores, adaptando os campos, comandos SQL e métodos para trabalhar com os dados dos clientes.

Com essa implementação, o sistema passa a ter mais uma funcionalidade de gerenciamento de cadastros.

### Funcionalidades da janela de clientes

A janela permitirá:

- **Adicionar:** cadastrar um novo cliente no banco de dados.
- **Buscar:** localizar um cliente pelo nome.
- **Editar:** alterar os dados de um cliente já cadastrado.
- **Excluir:** remover um cliente do banco de dados.
- **Limpar campos:** apagar as informações preenchidas na tela.
- **Acessar site:** abrir o endereço informado no navegador.
- **Gerar relatório:** criar um arquivo PDF com os clientes cadastrados.

### Arquivos criados no Eclipse

Foram criados três arquivos principais:

| Arquivo | Pacote | Responsabilidade |
|---|---|---|
| `frmCliente.java` | `view` | Interface gráfica e interação com o usuário |
| `Cliente.java` | `model` | Representação dos dados de um cliente |
| `ClienteController.java` | `controller` | Operações com o banco de dados e geração do PDF |

Também foi necessário adicionar o comando SQL para criar a tabela `clientes` no banco de dados.

---

## 2. Criando a tabela clientes no MySQL Workbench

Antes de utilizar a janela no Eclipse, é necessário criar a tabela responsável por armazenar os dados dos clientes.

No MySQL Workbench, execute o seguinte comando:

```sql
CREATE TABLE clientes (
    idCliente INT AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL,
    fone VARCHAR(20) NOT NULL,
    email VARCHAR(50),
    site VARCHAR(100),
    PRIMARY KEY (idCliente)
) DEFAULT CHARSET = utf8;
```

### Entendendo a estrutura da tabela

| Campo | Tipo | Função |
|---|---|---|
| `idCliente` | `INT AUTO_INCREMENT` | Identificador único gerado automaticamente |
| `nome` | `VARCHAR(50)` | Armazena o nome do cliente |
| `fone` | `VARCHAR(20)` | Armazena o telefone |
| `email` | `VARCHAR(50)` | Armazena o e-mail |
| `site` | `VARCHAR(100)` | Armazena o endereço do site |

**Explicação dos principais comandos:**

- `CREATE TABLE clientes`: cria uma tabela chamada `clientes`.
- `INT`: define um campo que armazena números inteiros.
- `AUTO_INCREMENT`: gera automaticamente um novo número para cada cliente cadastrado.
- `VARCHAR(n)`: define um campo de texto com limite de caracteres.
- `NOT NULL`: determina que o campo é obrigatório.
- `PRIMARY KEY`: define a chave primária, que identifica cada registro.
- `DEFAULT CHARSET = utf8`: define o conjunto de caracteres utilizado pela tabela.

**Observação importante:** os campos `email` e `site` não possuem `NOT NULL`. Portanto, podem ficar sem preenchimento no banco de dados. Já `nome` e `fone` são obrigatórios.

---

## 3. Classe Main.java — Acesso à janela de clientes

A classe `Main.java`, localizada no pacote `view`, representa a janela principal do BL-PDV.

Nela, foi adicionado um botão chamado `btnClientes`, responsável por abrir a janela de cadastro de clientes.

### Código do botão Clientes

```java
JButton btnClientes = new JButton("Clientes");

btnClientes.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        frmCliente cliente = new frmCliente();
        cliente.setVisible(true);
    }
});

btnClientes.setHorizontalAlignment(SwingConstants.LEFT);
btnClientes.setToolTipText("Clientes");
btnClientes.setIconTextGap(12);
btnClientes.setIcon(new ImageIcon(Main.class.getResource("/img/cliente.jpg")));
btnClientes.setForeground(Color.BLACK);
btnClientes.setFont(new Font("Arial", Font.BOLD, 15));
btnClientes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
btnClientes.setBorderPainted(false);
btnClientes.setBackground(new Color(123, 104, 238));
btnClientes.setBounds(10, 206, 176, 41);

panelLateral.add(btnClientes);
```

### Entendendo o código

1. `new JButton("Clientes")`: cria o botão com o texto Clientes.
2. `addActionListener()`: registra um evento para detectar quando o usuário clicar no botão.
3. `actionPerformed()`: executa os comandos definidos para o clique.
4. `new frmCliente()`: cria uma instância da janela de clientes.
5. `setVisible(true)`: torna a janela visível.
6. `setIcon()`: adiciona o ícone localizado em `/img/cliente.jpg`.
7. `setCursor()`: altera o cursor para o formato de mão ao passar sobre o botão.
8. `setBounds()`: define a posição e as dimensões do botão.
9. `panelLateral.add()`: adiciona o botão ao painel lateral da janela principal.

**Resultado:** ao clicar em Clientes no menu lateral do BL-PDV, a janela de cadastro será aberta.

### Outros recursos presentes na Main.java

Além do botão de clientes, a classe principal também possui:

- Verificação da conexão com o MySQL por meio de `db.testarConexao()`.
- Exibição do status da conexão com o banco de dados.
- Atualização da data do sistema pelo método `atualizarData()`.
- Atualização dos indicadores do Dashboard pelo método `atualizarDashboard()`.
- Botões para acessar fornecedores, produtos, informações sobre o sistema e sair.

O Dashboard utiliza os métodos da classe `ProdutoController` para apresentar a quantidade de produtos cadastrados, produtos com estoque baixo e produtos sem estoque.

---

## 4. Classe Cliente.java — Modelo de dados

A classe `Cliente.java`, localizada no pacote `model`, representa os dados de um cliente.

Ela funciona como um modelo que organiza as informações que serão utilizadas pelo restante do sistema.

### Código completo

```java
package model;

public class Cliente {

    // MODELO DE DADOS DA TABELA CLIENTES

    private int idCliente;
    private String nome;
    private String fone;
    private String email;
    private String site;

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFone() {
        return fone;
    }

    public void setFone(String fone) {
        this.fone = fone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }
}
```

### Atributos da classe

Os atributos representam as informações armazenadas na tabela `clientes`.

- `idCliente`: identificador do cliente.
- `nome`: nome do cliente.
- `fone`: telefone do cliente.
- `email`: endereço de e-mail.
- `site`: endereço do site.

Todos os atributos são `private`, ou seja, não podem ser acessados diretamente de outras classes.

Para acessar ou modificar esses valores, são utilizados os métodos Getters e Setters.

### Getters e Setters

**Getter:** método responsável por retornar o valor de um atributo.

Exemplo:

```java
public String getNome() {
    return nome;
}
```

Esse método devolve o nome armazenado no objeto.

**Setter:** método responsável por alterar o valor de um atributo.

Exemplo:

```java
public void setNome(String nome) {
    this.nome = nome;
}
```

O parâmetro `nome` recebe o valor informado, enquanto `this.nome` representa o atributo da própria classe.

Esse mecanismo faz parte do encapsulamento, um dos princípios da Programação Orientada a Objetos.

### Exemplo de utilização

```java
Cliente cliente = new Cliente();

cliente.setNome("Bruss Loza");
cliente.setFone("11999999999");
cliente.setEmail("bruss@email.com");
cliente.setSite("https://www.bruss.com.br");

System.out.println(cliente.getNome());
```

Nesse exemplo, criamos um objeto `Cliente`, armazenamos algumas informações nele e depois recuperamos o nome utilizando `getNome()`.

---

## 5. Classe frmCliente.java — Interface gráfica

A classe `frmCliente.java`, localizada no pacote `view`, é responsável pela janela de cadastro e gerenciamento de clientes.

Ela foi desenvolvida utilizando Java Swing, com a biblioteca FlatLaf para personalizar a aparência da interface.

### 5.1. Estrutura inicial

```java
package view;

import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URI;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.formdev.flatlaf.FlatDarkLaf;

import controller.ClienteController;
import model.Cliente;
import utils.Validador;
```

Os imports disponibilizam as classes e funcionalidades utilizadas na janela.

| Importação | Finalidade |
|---|---|
| `Cursor` | Altera o formato do cursor |
| `Desktop` | Permite abrir páginas no navegador |
| `Font` | Configura fontes dos componentes |
| `Toolkit` | Acessa recursos do sistema operacional |
| `ActionEvent` | Representa eventos de ação |
| `ActionListener` | Detecta ações, como cliques |
| `URI` | Representa endereços de recursos na internet |
| `ImageIcon` | Carrega imagens e ícones |
| `JButton` | Cria botões |
| `JDialog` | Cria janelas de diálogo |
| `JLabel` | Exibe textos e imagens |
| `JOptionPane` | Exibe mensagens e confirmações |
| `JTextField` | Cria campos de texto |
| `FlatDarkLaf` | Aplica o tema escuro do FlatLaf |
| `ClienteController` | Permite executar operações do cadastro |
| `Cliente` | Permite armazenar os dados do cliente em um objeto |
| `Validador` | Controla o preenchimento dos campos |

### 5.2. Declaração da classe e dos componentes

```java
public class frmCliente extends JDialog {

    private static final long serialVersionUID = 1L;

    private JTextField textNomeCli;
    private JTextField textFoneCli;
    private JTextField textEmailCli;
    private JTextField textSiteCli;
    private JTextField textIDCli;

    private JLabel lblIDCli;
    private JLabel lblNomeCli;
    private JLabel lblFoneCli;
    private JLabel lblEmailCli;
    private JLabel lblSiteCli;

    private JButton btnAdicionarCli;
    private JButton btnLimparCli;
    private JButton btnBuscarCli;
    private JButton btnEditarCli;
    private JButton btnAcessar2;
    private JButton btnRelatorioCli;
    private JButton btnDeletarCli;

    private JLabel lblNewLabel;
}
```

A classe herda de `JDialog`, permitindo criar uma janela de diálogo.

Os componentes são declarados como atributos da classe para que possam ser utilizados em diferentes métodos e eventos.

**Campos de texto:**

- `textIDCli`: exibe o identificador do cliente.
- `textNomeCli`: recebe o nome.
- `textFoneCli`: recebe o telefone.
- `textEmailCli`: recebe o e-mail.
- `textSiteCli`: recebe o endereço do site.

**Botões:**

- `btnAdicionarCli`: cadastra um cliente.
- `btnLimparCli`: limpa os campos.
- `btnBuscarCli`: procura um cliente.
- `btnEditarCli`: altera os dados.
- `btnAcessar2`: abre o site informado.
- `btnRelatorioCli`: gera o relatório em PDF.
- `btnDeletarCli`: exclui um cliente.

`serialVersionUID` é um identificador utilizado pelo mecanismo de serialização do Java.

### 5.3. Método main da janela

```java
public static void main(String[] args) {

    FlatDarkLaf.setup();

    try {
        frmCliente dialog = new frmCliente();

        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setVisible(true);

    } catch (Exception e) {
        e.printStackTrace();
    }
}
```

Esse método permite executar a janela de clientes individualmente, sem precisar iniciar o sistema inteiro pela classe `Main`.

- `FlatDarkLaf.setup()`: aplica o tema escuro.
- `new frmCliente()`: cria a janela.
- `setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE)`: fecha e libera a janela quando ela é encerrada.
- `setVisible(true)`: exibe a janela.
- `try/catch`: permite capturar e apresentar erros ocorridos durante a inicialização.

### 5.4. Construtor da janela

```java
public frmCliente() {

    setModal(true);
    setResizable(false);
    setTitle("Clientes");

    setIconImage(Toolkit.getDefaultToolkit()
        .getImage(frmCliente.class.getResource("/img/cliente.jpg")));

    setBounds(100, 100, 680, 480);
    getContentPane().setLayout(null);

    setLocationRelativeTo(null);

    ClienteController controller = new ClienteController();
    Cliente cliente = new Cliente();
}
```

O construtor configura a janela e prepara os objetos necessários para o funcionamento do cadastro.

**Configurações:**

- `setModal(true)`: impede a interação com a janela principal enquanto a janela de clientes estiver aberta.
- `setResizable(false)`: impede que o usuário altere o tamanho da janela.
- `setTitle("Clientes")`: define o título.
- `setIconImage()`: configura o ícone da janela.
- `setBounds()`: define posição e tamanho.
- `setLayout(null)`: permite posicionar os componentes manualmente.
- `setLocationRelativeTo(null)`: centraliza a janela na tela.

**Criação dos objetos:**

```java
ClienteController controller = new ClienteController();
Cliente cliente = new Cliente();
```

O primeiro objeto permite acessar os métodos da classe `ClienteController`.

O segundo representa o cliente cujos dados serão preenchidos e enviados ao controller.

---

## 6. Campos de identificação e cadastro

A janela possui campos para identificar e preencher os dados do cliente.

### Campo ID

```java
lblIDCli = new JLabel("ID");
lblIDCli.setFont(new Font("Arial", Font.BOLD, 14));
lblIDCli.setEnabled(false);

textIDCli = new JTextField();
textIDCli.setEnabled(false);
textIDCli.setColumns(10);
textIDCli.setBounds(37, 31, 96, 20);

getContentPane().add(textIDCli);
```

O ID é preenchido automaticamente quando um cliente é localizado.

Por isso, o campo é desabilitado para impedir que o usuário altere manualmente o identificador.

### Campo Nome

```java
textNomeCli = new JTextField();
textNomeCli.setColumns(10);
textNomeCli.setBounds(56, 110, 281, 33);

getContentPane().add(textNomeCli);

textNomeCli.setDocument(new Validador(50, "texto"));
```

O campo recebe o nome do cliente.

O `Validador` limita o preenchimento a 50 caracteres e utiliza a configuração `"texto"` para aplicar a validação correspondente.

### Campo Telefone

```java
textFoneCli = new JTextField();
textFoneCli.setColumns(10);
textFoneCli.setBounds(57, 154, 148, 26);

getContentPane().add(textFoneCli);

textFoneCli.setDocument(new Validador(20));
```

Recebe o telefone do cliente e limita a quantidade de caracteres a 20.

### Campo E-mail

```java
textEmailCli = new JTextField();
textEmailCli.setColumns(10);
textEmailCli.setBounds(57, 191, 281, 26);

getContentPane().add(textEmailCli);

textEmailCli.setDocument(new Validador(50));
```

Recebe o endereço de e-mail, permitindo até 50 caracteres.

### Campo Site

```java
textSiteCli = new JTextField();
textSiteCli.setColumns(10);
textSiteCli.setBounds(57, 236, 281, 27);

getContentPane().add(textSiteCli);
```

Recebe o endereço do site do cliente.

**Observação:** no código apresentado, esse campo não recebeu uma configuração de `Validador`. Portanto, diferentemente dos demais campos, não existe nele um limite adicional configurado pela classe `Validador`.

---

## 7. Botão Adicionar — Cadastro de clientes

O botão Adicionar envia os dados preenchidos na interface para o banco de dados.

### Código do evento

```java
btnAdicionarCli = new JButton("");

btnAdicionarCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        if (textNomeCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o nome do cliente."
            );

            textNomeCli.requestFocus();

        } else if (textFoneCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o telefone do cliente."
            );

        } else {

            // TRANSFERIR OS DADOS DA TELA PARA O OBJETO

            cliente.setNome(textNomeCli.getText());
            cliente.setFone(textFoneCli.getText());
            cliente.setEmail(textEmailCli.getText());
            cliente.setSite(textSiteCli.getText());

            // ENVIAR O OBJETO PARA O CONTROLLER

            controller.Adicionar(cliente);

            // MENSAGEM DE CONFIRMAÇÃO

            JOptionPane.showMessageDialog(
                null,
                "Cliente adicionado com sucesso."
            );

            limparCampos();
        }
    }
});
```

### Entendendo a validação

Antes de cadastrar, o programa verifica se os campos obrigatórios foram preenchidos.

```java
textNomeCli.getText().isBlank()
```

Verifica se o campo de nome está vazio ou contém somente espaços em branco.

Caso esteja vazio, o sistema apresenta uma mensagem e utiliza:

```java
textNomeCli.requestFocus();
```

Esse comando posiciona o cursor no campo Nome.

A mesma lógica é utilizada para verificar o telefone.

### Transferência dos dados para o objeto

```java
cliente.setNome(textNomeCli.getText());
cliente.setFone(textFoneCli.getText());
cliente.setEmail(textEmailCli.getText());
cliente.setSite(textSiteCli.getText());
```

Aqui acontece a transferência das informações da interface gráfica para o objeto `Cliente`.

Cada `getText()` recupera o conteúdo de um campo, enquanto cada `set...()` armazena esse conteúdo no atributo correspondente do objeto.

### Envio para o controller

```java
controller.Adicionar(cliente);
```

O objeto preenchido é enviado ao método `Adicionar()` da classe `ClienteController`, que executa o comando SQL para inserir os dados na tabela.

Após isso, o programa apresenta a mensagem de confirmação e chama:

```java
limparCampos();
```

**Observação importante:** no código apresentado, `Adicionar()` não retorna um resultado que confirme se o cadastro foi realizado. Por isso, a mensagem de sucesso aparece mesmo que ocorra algum erro no banco de dados. Em uma versão mais robusta, o método deve retornar `boolean`, e a interface deve apresentar a mensagem de sucesso somente quando a operação realmente funcionar.

### Configurações visuais do botão

```java
btnAdicionarCli.setCursor(
    Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
);

btnAdicionarCli.setToolTipText("Adicionar");

btnAdicionarCli.setIcon(
    new ImageIcon(frmCliente.class.getResource("/img/addcliente.jpg"))
);

btnAdicionarCli.setBounds(17, 342, 89, 73);

getContentPane().add(btnAdicionarCli);
```

O botão utiliza um ícone de adição, apresenta uma dica ao passar o mouse e altera o cursor para uma mão.

---

## 8. Botão Limpar — Limpeza dos campos

O botão Limpar apaga as informações preenchidas na janela, permitindo iniciar um novo cadastro ou uma nova busca.

### Código do evento

```java
btnLimparCli = new JButton("");

btnLimparCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        limparCampos();
    }
});

btnLimparCli.setToolTipText("Limpar campos");

btnLimparCli.setIcon(
    new ImageIcon(frmCliente.class.getResource("/img/limpar.jpg"))
);

btnLimparCli.setCursor(
    Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
);

btnLimparCli.setBounds(417, 346, 89, 73);

getContentPane().add(btnLimparCli);
```

Ao clicar, o botão chama o método `limparCampos()`.

### Método limparCampos()

```java
void limparCampos() {

    textIDCli.setText(null);
    textNomeCli.setText(null);
    textFoneCli.setText(null);
    textEmailCli.setText(null);
    textSiteCli.setText(null);

    btnAdicionarCli.setEnabled(true);
}
```

O método limpa os campos utilizando `setText(null)`.

Depois, habilita novamente o botão Adicionar.

**Atenção:** na versão apresentada, o método não redefine o estado dos botões Editar e Excluir. Para que a tela volte completamente ao estado inicial, também é recomendável desabilitar esses dois botões ao limpar os campos.

---

## 9. Botão Buscar — Localização de clientes

O botão Buscar permite procurar um cliente pelo nome informado.

### Código do evento

```java
btnBuscarCli = new JButton("Buscar");

btnBuscarCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        if (textNomeCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Informe o nome do cliente"
            );

            textNomeCli.requestFocus();

        } else {

            String nome = textNomeCli.getText();

            Cliente cliente = controller.buscar(nome);

            if (cliente != null) {

                textIDCli.setText(
                    String.valueOf(cliente.getIdCliente())
                );

                textNomeCli.setText(cliente.getNome());
                textFoneCli.setText(cliente.getFone());
                textEmailCli.setText(cliente.getEmail());
                textSiteCli.setText(cliente.getSite());

                btnAdicionarCli.setEnabled(false);

            } else {

                JOptionPane.showMessageDialog(
                    null,
                    "Cliente não cadastrado"
                );

                limparCampos();
            }
        }
    }
});
```

### Funcionamento da busca

Primeiramente, o programa verifica se o campo Nome foi preenchido.

Caso esteja vazio, apresenta uma mensagem solicitando que o usuário informe o nome.

Se houver um nome, ele é armazenado na variável:

```java
String nome = textNomeCli.getText();
```

Em seguida, o controller é chamado:

```java
Cliente cliente = controller.buscar(nome);
```

O método `buscar()` consulta o banco de dados e retorna um objeto `Cliente` quando encontra um registro.

### Verificação do resultado

```java
if (cliente != null)
```

Verifica se a busca encontrou algum cliente.

Se o objeto não for `null`, significa que os dados foram encontrados e podem ser apresentados nos campos da interface.

### Preenchimento automático

```java
textIDCli.setText(String.valueOf(cliente.getIdCliente()));
textNomeCli.setText(cliente.getNome());
textFoneCli.setText(cliente.getFone());
textEmailCli.setText(cliente.getEmail());
textSiteCli.setText(cliente.getSite());
```

Os métodos `get...()` recuperam as informações armazenadas no objeto.

O método `String.valueOf()` converte o ID, que é um número inteiro, para texto, permitindo preencher o `JTextField`.

Depois da busca:

```java
btnAdicionarCli.setEnabled(false);
```

O botão Adicionar é desabilitado para evitar que o usuário cadastre novamente o mesmo registro enquanto está trabalhando com um cliente localizado.

**Observação importante:** o código apresentado não habilita explicitamente os botões Editar e Excluir após uma busca. Caso eles estejam desabilitados inicialmente, será necessário habilitá-los quando um cliente for encontrado.

---

## 10. Botão Editar — Alteração dos dados

O botão Editar permite modificar as informações de um cliente já cadastrado.

### Código do evento

```java
btnEditarCli = new JButton("");

btnEditarCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        if (textNomeCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o nome do cliente"
            );

            textNomeCli.requestFocus();

        } else if (textFoneCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o telefone do cliente"
            );

            textFoneCli.requestFocus();

        } else if (textEmailCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o email do cliente"
            );

            textEmailCli.requestFocus();

        } else if (textSiteCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Preencha o site do cliente"
            );

            textSiteCli.requestFocus();

        } else {

            cliente.setIdCliente(
                Integer.parseInt(textIDCli.getText())
            );

            cliente.setNome(textNomeCli.getText());
            cliente.setFone(textFoneCli.getText());
            cliente.setEmail(textEmailCli.getText());
            cliente.setSite(textSiteCli.getText());

            controller.editarCliente(cliente);

            JOptionPane.showMessageDialog(
                null,
                "Dados do cliente alterado"
            );

            limparCampos();
        }
    }
});
```

### Funcionamento

Antes de editar, o programa verifica os campos preenchidos.

Se algum deles estiver vazio, apresenta uma mensagem solicitando a correção.

Depois, recupera o ID do cliente:

```java
cliente.setIdCliente(
    Integer.parseInt(textIDCli.getText())
);
```

O método `getText()` retorna uma String, mas o atributo `idCliente` é do tipo `int`.

Por isso, é utilizado:

```java
Integer.parseInt()
```

Esse método converte um texto numérico em um número inteiro.

Em seguida, os dados atualizados são armazenados no objeto `Cliente` e enviados ao controller:

```java
controller.editarCliente(cliente);
```

O controller executa um comando `UPDATE` no banco de dados.

Ao terminar, a interface apresenta a mensagem e limpa os campos.

**Observação importante:** embora a tabela permita que `email` e `site` fiquem vazios, a validação apresentada no botão Editar exige o preenchimento dos dois campos. Se a intenção for manter esses campos opcionais também na interface, essas duas verificações devem ser retiradas.

---

## 11. Botão Acessar — Abrir o site do cliente

O botão Acessar permite abrir no navegador o endereço informado no campo Site.

### Código do evento

```java
btnAcessar2 = new JButton("Acessar");

btnAcessar2.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        String site = textSiteCli.getText();

        link(site);
    }
});
```

Primeiro, o programa recupera o conteúdo do campo Site e armazena na variável `site`.

Depois, chama o método `link()`.

### Método link()

```java
private void link(String url) {

    Desktop desktop = Desktop.getDesktop();

    try {

        URI uri = new URI(url);

        desktop.browse(uri);

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
            null,
            "Digite um formato válido de site\nExemplo: https://www.bruss.com.br"
        );

        textSiteCli.requestFocus();
    }
}
```

**Entendendo os comandos:**

- `Desktop.getDesktop()`: acessa os recursos de integração com o ambiente gráfico do sistema operacional.
- `new URI(url)`: cria um objeto URI a partir do endereço informado.
- `desktop.browse(uri)`: solicita a abertura do endereço no navegador padrão.
- `catch`: captura possíveis erros durante a criação ou abertura do endereço.
- `requestFocus()`: retorna o cursor ao campo Site.

O endereço deve ser informado em um formato válido, preferencialmente incluindo o protocolo `https://`.

**Boa prática:** em aplicações mais robustas, é recomendável verificar se o recurso Desktop está disponível antes de utilizá-lo, por meio de `Desktop.isDesktopSupported()`.

---

## 12. Botão Gerar Relatório — PDF de clientes

O botão Relatório permite gerar um documento PDF contendo os clientes cadastrados no banco de dados.

### Código do evento

```java
btnRelatorioCli = new JButton("");

btnRelatorioCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        controller.gerarRelatorioFornecedores();

    }
});
```

O botão chama um método da classe `ClienteController`.

**Correção importante:** apesar de o código apresentado chamar `gerarRelatorioFornecedores()`, o relatório é de clientes. Para manter a organização e evitar confusão, o método deve ser renomeado para:

```java
controller.gerarRelatorioClientes();
```

A alteração deve ser feita tanto na classe `ClienteController` quanto na chamada realizada pela interface.

### Configurações visuais

```java
btnRelatorioCli.setToolTipText("Gerar relatório");

btnRelatorioCli.setIcon(
    new ImageIcon(frmCliente.class.getResource("/img/pdf.jpg"))
);

btnRelatorioCli.setCursor(
    Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
);

btnRelatorioCli.setBounds(316, 343, 89, 73);

getContentPane().add(btnRelatorioCli);
```

O botão utiliza o ícone de PDF e apresenta a dica Gerar relatório.

---

## 13. Botão Excluir — Remoção de clientes

O botão Excluir permite remover um cliente já cadastrado.

### Código do evento

```java
btnDeletarCli = new JButton("");

btnDeletarCli.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        if (textNomeCli.getText().isBlank()) {

            JOptionPane.showMessageDialog(
                null,
                "Digite o nome do cliente"
            );

            textNomeCli.requestFocus();

        } else {

            int idCliente = Integer.parseInt(textIDCli.getText());

            int resposta = JOptionPane.showConfirmDialog(
                null,
                "Deseja realmente excluir este cliente?",
                "Atenção!",
                JOptionPane.YES_NO_OPTION
            );

            if (resposta == JOptionPane.YES_OPTION) {

                controller.excluir(idCliente);

                limparCampos();

                JOptionPane.showMessageDialog(
                    null,
                    "Cliente excluído com sucesso."
                );
            }
        }
    }
});
```

### Funcionamento da exclusão

Primeiro, o programa verifica se o campo Nome está preenchido.

Depois, recupera o identificador do cliente:

```java
int idCliente = Integer.parseInt(textIDCli.getText());
```

O ID será utilizado para identificar exatamente qual registro deve ser removido.

### Confirmação antes de excluir

```java
int resposta = JOptionPane.showConfirmDialog(
    null,
    "Deseja realmente excluir este cliente?",
    "Atenção!",
    JOptionPane.YES_NO_OPTION
);
```

O `showConfirmDialog()` apresenta uma caixa de diálogo solicitando a confirmação do usuário.

O resultado é armazenado na variável `resposta`.

```java
if (resposta == JOptionPane.YES_OPTION)
```

A exclusão somente acontece quando o usuário seleciona Sim.

Caso confirme, o programa chama:

```java
controller.excluir(idCliente);
```

Depois, limpa os campos e apresenta a mensagem de confirmação.

**Observação importante:** a exclusão utiliza o ID, que é mais seguro do que utilizar o nome, pois podem existir clientes diferentes com nomes iguais. Também é importante verificar se o ID está preenchido antes de executar `Integer.parseInt()`.

---

## 14. Classe ClienteController.java — Operações com o banco de dados

A classe `ClienteController.java`, localizada no pacote `controller`, é responsável por realizar as operações de cadastro, consulta, edição, exclusão e geração do relatório.

Ela faz a comunicação entre a interface gráfica e o banco de dados MySQL.

### 14.1. Importações

```java
package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import database.Database;
import model.Cliente;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
```

Essas importações permitem trabalhar com banco de dados, arquivos, datas e geração de documentos PDF.

| Classe | Finalidade |
|---|---|
| `Connection` | Representa a conexão com o banco |
| `PreparedStatement` | Executa comandos SQL parametrizados |
| `ResultSet` | Armazena os resultados de uma consulta |
| `Desktop` | Permite abrir o PDF no sistema |
| `File` | Representa um arquivo |
| `FileOutputStream` | Permite gravar dados em um arquivo |
| `LocalDateTime` | Obtém data e hora |
| `DateTimeFormatter` | Formata datas e horários |
| `Database` | Gerencia a conexão com o MySQL |
| `Cliente` | Representa os dados do cliente |
| `Document` | Cria o documento PDF |
| `Element` | Define propriedades de alinhamento |
| `Font` | Configura fontes do PDF |
| `PageSize` | Define o tamanho da página |
| `Paragraph` | Adiciona parágrafos ao documento |
| `PdfPTable` | Cria tabelas no PDF |
| `PdfWriter` | Escreve o conteúdo no arquivo PDF |

### 14.2. Criação do objeto Database

```java
public class ClienteController {

    Database database = new Database();
}
```

O objeto `database` permite utilizar os métodos da classe `Database`, principalmente `conectar()`, responsável por estabelecer a conexão com o MySQL.

---

## 15. Método Adicionar — INSERT

O método `Adicionar()` insere um novo cliente na tabela `clientes`.

### Código

```java
public void Adicionar(Cliente cliente) {

    try {

        String sql = """
            INSERT INTO clientes (nome, fone, email, site)
            VALUES (?, ?, ?, ?)
        """;

        Connection con = database.conectar();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getFone());
        stmt.setString(3, cliente.getEmail());
        stmt.setString(4, cliente.getSite());

        stmt.executeUpdate();

        stmt.close();
        con.close();

    } catch (Exception e) {

        System.out.println(e);
    }
}
```

### Entendendo o comando SQL

```sql
INSERT INTO clientes (nome, fone, email, site)
VALUES (?, ?, ?, ?)
```

O comando `INSERT INTO` insere um novo registro na tabela.

Os pontos de interrogação representam parâmetros que serão preenchidos pelo Java.

Não é necessário informar o campo `idCliente`, pois ele é gerado automaticamente pelo `AUTO_INCREMENT`.

### PreparedStatement

```java
PreparedStatement stmt = con.prepareStatement(sql);
```

O `PreparedStatement` prepara o comando SQL para receber os valores.

Em seguida, os parâmetros são preenchidos:

```java
stmt.setString(1, cliente.getNome());
stmt.setString(2, cliente.getFone());
stmt.setString(3, cliente.getEmail());
stmt.setString(4, cliente.getSite());
```

Cada número representa a posição de um ponto de interrogação no comando SQL.

| Posição | Informação |
|---|---|
| 1 | Nome |
| 2 | Telefone |
| 3 | E-mail |
| 4 | Site |

### Execução

```java
stmt.executeUpdate();
```

Executa o comando de inserção no banco de dados.

O método `executeUpdate()` é utilizado em operações que modificam os dados, como `INSERT`, `UPDATE` e `DELETE`.

Por fim, são encerrados o comando e a conexão:

```java
stmt.close();
con.close();
```

---

## 16. Método buscar — SELECT

O método `buscar()` consulta a tabela `clientes` e procura registros pelo nome.

### Código

```java
public Cliente buscar(String nome) {

    try {

        String sql = """
            SELECT idCliente, nome, fone, email, site
            FROM clientes
            WHERE nome LIKE ?
        """;

        Cliente cliente = null;

        Connection con = database.conectar();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, "%" + nome + "%");

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {

            cliente = new Cliente();

            cliente.setIdCliente(rs.getInt("idCliente"));
            cliente.setNome(rs.getString("nome"));
            cliente.setFone(rs.getString("fone"));
            cliente.setEmail(rs.getString("email"));
            cliente.setSite(rs.getString("site"));
        }

        rs.close();
        stmt.close();
        con.close();

        return cliente;

    } catch (Exception e) {

        System.out.println(e);

        return null;
    }
}
```

### Entendendo o SELECT

```sql
SELECT idCliente, nome, fone, email, site
FROM clientes
WHERE nome LIKE ?
```

- `SELECT`: seleciona informações.
- `FROM clientes`: indica a tabela consultada.
- `WHERE`: estabelece uma condição para filtrar os resultados.
- `LIKE`: permite realizar buscas por correspondência de texto.

### Utilização do LIKE

```java
stmt.setString(1, "%" + nome + "%");
```

O caractere `%` representa qualquer sequência de caracteres.

Isso permite procurar parte do nome, em vez de exigir que o texto seja exatamente igual ao conteúdo armazenado.

Exemplo:

Se existir o cliente `Bruss Loza`, uma busca por `Bruss` poderá encontrar esse registro.

### ResultSet

```java
ResultSet rs = stmt.executeQuery();
```

O `ResultSet` recebe os resultados da consulta.

O método:

```java
rs.next()
```

avança para o próximo registro encontrado e retorna `true` quando existe um resultado disponível.

Se encontrar um cliente, o programa cria um objeto:

```java
cliente = new Cliente();
```

Depois, utiliza os métodos `set...()` para preencher os atributos com os valores retornados pelo banco.

### Retorno

```java
return cliente;
```

Se encontrar um cliente, retorna o objeto preenchido.

Se não encontrar nenhum registro, o objeto continuará com valor `null`.

**Observação importante:** como a busca utiliza `LIKE`, podem existir vários resultados para o mesmo trecho de nome. O código apresentado utiliza somente o primeiro resultado encontrado, pois não percorre todos os registros. Para uma pesquisa mais completa, seria necessário apresentar uma lista de resultados ou utilizar um identificador único.

---

## 17. Método editarCliente — UPDATE

O método `editarCliente()` atualiza as informações de um cliente já cadastrado.

### Código

```java
public void editarCliente(Cliente cliente) {

    try {

        String sql = """
            UPDATE clientes
            SET nome = ?, fone = ?, email = ?, site = ?
            WHERE idCliente = ?
        """;

        Connection con = database.conectar();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, cliente.getNome());
        stmt.setString(2, cliente.getFone());
        stmt.setString(3, cliente.getEmail());
        stmt.setString(4, cliente.getSite());

        stmt.setInt(5, cliente.getIdCliente());

        stmt.executeUpdate();

        stmt.close();
        con.close();

    } catch (Exception e) {

        System.out.println(e);
    }
}
```

### Entendendo o UPDATE

```sql
UPDATE clientes
SET nome = ?, fone = ?, email = ?, site = ?
WHERE idCliente = ?
```

O comando `UPDATE` modifica informações de registros existentes.

- `UPDATE clientes`: informa qual tabela será atualizada.
- `SET`: define os campos que receberão novos valores.
- `WHERE idCliente = ?`: determina qual cliente será alterado.

O `WHERE` é fundamental. Sem ele, o comando poderia modificar todos os registros da tabela.

### Preenchimento dos parâmetros

Os quatro primeiros parâmetros representam os novos dados do cliente.

O quinto parâmetro representa o ID utilizado para localizar o registro correto.

```java
stmt.setInt(5, cliente.getIdCliente());
```

Como o ID é um número inteiro, utilizamos `setInt()`.

Depois, o comando é executado por:

```java
stmt.executeUpdate();
```

---

## 18. Método gerarRelatorioClientes — Relatório em PDF

O relatório permite visualizar os clientes cadastrados em um documento PDF.

O projeto utiliza a biblioteca OpenPDF para criar o arquivo.

**Atenção:** no código recebido, o método está chamado `gerarRelatorioFornecedores()`. Como ele consulta a tabela `clientes` e gera um relatório de clientes, o nome correto para esta etapa é `gerarRelatorioClientes()`.

### Código completo com o nome corrigido

```java
public void gerarRelatorioClientes() {

    try {

        String sql = """
            SELECT nome, fone, email, site
            FROM clientes
            ORDER BY nome
        """;

        Connection con = database.conectar();

        PreparedStatement stmt = con.prepareStatement(sql);

        ResultSet rs = stmt.executeQuery();

        Document documento = new Document(PageSize.A4);

        String caminho = "clientes.pdf";

        PdfWriter.getInstance(
            documento,
            new FileOutputStream(caminho)
        );

        documento.open();

        Font fonteTitulo = new Font(
            Font.getFamilyIndex("Helvetica"),
            16,
            Font.BOLD
        );

        Paragraph titulo = new Paragraph(
            "RELATÓRIO DE CLIENTES",
            fonteTitulo
        );

        titulo.setAlignment(Element.ALIGN_CENTER);

        documento.add(titulo);

        DateTimeFormatter formatoDataHora =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String dataHora = LocalDateTime.now()
            .format(formatoDataHora);

        Paragraph data = new Paragraph(
            "Data de emissão: " + dataHora
        );

        data.setAlignment(Element.ALIGN_CENTER);

        documento.add(data);

        documento.add(new Paragraph(" "));

        // TABELA

        PdfPTable tabela = new PdfPTable(4);

        tabela.setWidths(new float[] {
            3.0f, 2.0f, 3.0f, 4.0f
        });

        tabela.setWidthPercentage(100);

        // CABEÇALHO DA TABELA

        tabela.addCell("Nome");
        tabela.addCell("Fone");
        tabela.addCell("Email");
        tabela.addCell("Site");

        // DADOS DOS CLIENTES

        int quantidade = 0;

        while (rs.next()) {

            tabela.addCell(rs.getString("nome"));
            tabela.addCell(rs.getString("fone"));
            tabela.addCell(rs.getString("email"));
            tabela.addCell(rs.getString("site"));

            quantidade++;
        }

        documento.add(tabela);

        documento.add(new Paragraph(" "));

        Font fonteTotal = new Font(
            Font.getFamilyIndex("Helvetica"),
            10,
            Font.BOLD
        );

        Paragraph total = new Paragraph(
            "Total de clientes: " + quantidade,
            fonteTotal
        );

        total.setAlignment(Element.ALIGN_RIGHT);

        documento.add(total);

        documento.close();

        rs.close();
        stmt.close();
        con.close();

        // ABRIR O PDF AUTOMATICAMENTE

        File arquivo = new File(caminho);

        Desktop.getDesktop().open(arquivo);

    } catch (Exception e) {

        System.out.println(e);
    }
}
```

### 18.1. Consulta ao banco de dados

```sql
SELECT nome, fone, email, site
FROM clientes
ORDER BY nome
```

O comando recupera os dados dos clientes cadastrados.

`ORDER BY nome` organiza os registros em ordem alfabética pelo nome.

### 18.2. Criação do documento

```java
Document documento = new Document(PageSize.A4);

String caminho = "clientes.pdf";

PdfWriter.getInstance(
    documento,
    new FileOutputStream(caminho)
);
```

- `Document`: representa o documento PDF.
- `PageSize.A4`: define o tamanho da página.
- `caminho`: determina o nome do arquivo.
- `FileOutputStream`: permite gravar o arquivo no computador.
- `PdfWriter.getInstance()`: associa o documento ao arquivo de saída.

### 18.3. Abertura do documento

```java
documento.open();
```

Abre o documento para receber os elementos que serão adicionados.

### 18.4. Título do relatório

```java
Font fonteTitulo = new Font(
    Font.getFamilyIndex("Helvetica"),
    16,
    Font.BOLD
);

Paragraph titulo = new Paragraph(
    "RELATÓRIO DE CLIENTES",
    fonteTitulo
);

titulo.setAlignment(Element.ALIGN_CENTER);

documento.add(titulo);
```

Primeiro, é criada uma fonte Helvetica, tamanho 16 e em negrito.

Depois, o título é criado por meio de `Paragraph`.

`Element.ALIGN_CENTER` centraliza o texto na página.

Por fim, `documento.add()` adiciona o título ao PDF.

### 18.5. Data e horário de emissão

```java
DateTimeFormatter formatoDataHora =
    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

String dataHora = LocalDateTime.now()
    .format(formatoDataHora);
```

`LocalDateTime.now()` recupera a data e a hora atuais do computador.

O `DateTimeFormatter` define como essas informações serão apresentadas.

| Símbolo | Significado |
|---|---|
| `dd` | Dia |
| `MM` | Mês |
| `yyyy` | Ano |
| `HH` | Hora |
| `mm` | Minutos |

Exemplo de resultado: `01/12/2026 21:30`.

Depois, a informação é adicionada ao documento:

```java
Paragraph data = new Paragraph(
    "Data de emissão: " + dataHora
);

data.setAlignment(Element.ALIGN_CENTER);

documento.add(data);
```

### 18.6. Criação da tabela

```java
PdfPTable tabela = new PdfPTable(4);
```

Cria uma tabela com quatro colunas.

```java
tabela.setWidths(new float[] {
    3.0f, 2.0f, 3.0f, 4.0f
});
```

Define a proporção de largura entre as colunas.

```java
tabela.setWidthPercentage(100);
```

Determina que a tabela ocupará 100% da largura disponível no documento.

### 18.7. Cabeçalho da tabela

```java
tabela.addCell("Nome");
tabela.addCell("Fone");
tabela.addCell("Email");
tabela.addCell("Site");
```

Adiciona os títulos das quatro colunas.

### 18.8. Preenchimento dos dados

```java
int quantidade = 0;

while (rs.next()) {

    tabela.addCell(rs.getString("nome"));
    tabela.addCell(rs.getString("fone"));
    tabela.addCell(rs.getString("email"));
    tabela.addCell(rs.getString("site"));

    quantidade++;
}
```

O `while` percorre todos os registros retornados pelo banco de dados.

A cada repetição:

1. `rs.next()` avança para o próximo cliente.
2. `rs.getString("nome")` recupera o nome.
3. `rs.getString("fone")` recupera o telefone.
4. `rs.getString("email")` recupera o e-mail.
5. `rs.getString("site")` recupera o site.
6. `tabela.addCell()` adiciona cada informação à tabela.
7. `quantidade++` aumenta o contador de clientes.

Quando não existem mais registros, o laço termina.

### 18.9. Total de clientes

```java
documento.add(tabela);

documento.add(new Paragraph(" "));

Font fonteTotal = new Font(
    Font.getFamilyIndex("Helvetica"),
    10,
    Font.BOLD
);

Paragraph total = new Paragraph(
    "Total de clientes: " + quantidade,
    fonteTotal
);

total.setAlignment(Element.ALIGN_RIGHT);

documento.add(total);
```

Primeiro, a tabela é adicionada ao PDF.

Depois, é criado um parágrafo com a quantidade total de clientes encontrados.

`Element.ALIGN_RIGHT` alinha o total à direita.

### 18.10. Finalização e abertura do PDF

```java
documento.close();

rs.close();
stmt.close();
con.close();
```

O documento é finalizado e os recursos utilizados na consulta são encerrados.

Depois:

```java
File arquivo = new File(caminho);

Desktop.getDesktop().open(arquivo);
```

O arquivo é localizado pelo caminho informado e aberto automaticamente no programa padrão para PDFs.

**Observação importante:** o método original não verifica se a conexão retornada por `database.conectar()` é válida antes de utilizá-la. Também é recomendável garantir o fechamento de `ResultSet`, `PreparedStatement` e `Connection` mesmo quando ocorre uma exceção, utilizando `try-with-resources`. O documento deve ser fechado após sua abertura, inclusive quando houver falhas durante a geração.

---

## 19. Método excluir — DELETE

O método `excluir()` remove um cliente da tabela `clientes` utilizando seu ID.

### Código

```java
public void excluir(int idCliente) {

    try {

        String sql = """
            DELETE FROM clientes
            WHERE idCliente = ?
        """;

        Connection con = database.conectar();

        PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setInt(1, idCliente);

        stmt.executeUpdate();

        stmt.close();
        con.close();

    } catch (Exception e) {

        System.out.println(e);
    }
}
```

### Entendendo o DELETE

```sql
DELETE FROM clientes
WHERE idCliente = ?
```

- `DELETE FROM`: remove registros de uma tabela.
- `clientes`: informa a tabela onde ocorrerá a exclusão.
- `WHERE`: determina qual registro será removido.
- `idCliente = ?`: identifica o cliente pelo ID.

O valor é preenchido por:

```java
stmt.setInt(1, idCliente);
```

Como o ID é inteiro, utiliza-se `setInt()`.

Depois, o comando é executado:

```java
stmt.executeUpdate();
```

Por fim, o comando e a conexão são encerrados.

**Atenção:** o `WHERE` é indispensável. Sem ele, o comando poderia excluir todos os registros da tabela.

---

## 20. Entendendo a relação entre as três classes

O funcionamento do cadastro depende da comunicação entre `frmCliente`, `Cliente` e `ClienteController`.

Cada classe possui uma responsabilidade específica.

<escape>
┌──────────────────────────────┐
│          frmCliente          │
│                              │
│ Interface gráfica            │
│ Campos, botões e eventos     │
└──────────────┬───────────────┘
               │
               │ Envia e recebe dados
               ▼
┌──────────────────────────────┐
│            Cliente           │
│                              │
│ Modelo de dados              │
│ ID, nome, fone, email, site  │
└──────────────┬───────────────┘
               │
               │ Objeto utilizado
               ▼
┌──────────────────────────────┐
│       ClienteController      │
│                              │
│ INSERT, SELECT, UPDATE,      │
│ DELETE e geração de PDF      │
└──────────────┬───────────────┘
               │
               │ JDBC / SQL
               ▼
┌──────────────────────────────┐
│          MySQL               │
│                              │
│         Tabela               │
│          clientes            │
└──────────────────────────────┘
</escape>

### Resumo das responsabilidades

**frmCliente — View**

É a parte visual. Recebe os dados digitados, apresenta mensagens e chama os métodos do controller.

**Cliente — Model**

Representa os dados do cliente por meio de atributos, Getters e Setters.

**ClienteController — Controller**

Executa as operações necessárias no banco de dados e gera o relatório em PDF.

Essa separação facilita a organização e a manutenção do sistema, pois cada classe possui uma responsabilidade definida.

---

## 21. Pontos importantes para revisar no código

O código apresentado contém alguns detalhes que precisam ser ajustados ou considerados para que o cadastro funcione corretamente.

| Local | Situação | Ajuste recomendado |
|---|---|---|
| `frmCliente` | O arquivo é chamado no texto como `frmClientes`, mas o código utiliza `frmCliente` | Manter o mesmo nome no arquivo, na classe e nas chamadas |
| Botão Relatório | Chama `gerarRelatorioFornecedores()` | Renomear para `gerarRelatorioClientes()` |
| Total do PDF | O texto original informa total de fornecedores | Alterar para `Total de clientes` |
| Botão Adicionar | Apresenta sucesso mesmo se o INSERT falhar | Fazer o controller retornar um resultado da operação |
| Botão Excluir | Converte o ID sem verificar se está preenchido | Verificar o ID antes de executar `parseInt()` |
| Botão Limpar | Só habilita novamente Adicionar | Redefinir também os estados dos botões Editar e Excluir |
| Busca | Retorna somente o primeiro cliente encontrado | Considerar uma lista quando houver nomes repetidos |
| Edição | Exige e-mail e site preenchidos | Ajustar se esses campos forem opcionais também na interface |
| Conexão | Não verifica se `conectar()` retornou uma conexão válida | Tratar a possibilidade de falha na conexão |

**Padronização de nomes:** em Java, é uma boa prática iniciar nomes de métodos com letra minúscula. Assim, o método `Adicionar()` poderia ser renomeado para `adicionar()`. Se isso for feito, a chamada na `frmCliente` também deverá ser atualizada.

---

## 22. Testes finais do cadastro de clientes

Depois de criar a tabela e finalizar as classes, é importante testar cada funcionalidade.

### Teste 1 — Adicionar cliente

1. Abra o BL-PDV.
2. Clique em Clientes.
3. Preencha o nome e o telefone.
4. Preencha também o e-mail e o site, se desejar.
5. Clique em Adicionar.
6. Confira se o registro foi inserido na tabela `clientes`.

Consulta para verificar:

```sql
SELECT * FROM clientes;
```

### Teste 2 — Buscar cliente

1. Informe um nome ou parte dele.
2. Clique em Buscar.
3. Confira se os dados aparecem nos campos.
4. Verifique se o ID foi preenchido corretamente.

### Teste 3 — Editar cliente

1. Busque um cliente cadastrado.
2. Altere alguma informação.
3. Clique em Editar.
4. Consulte novamente a tabela no Workbench.
5. Verifique se os dados foram atualizados.

### Teste 4 — Excluir cliente

1. Busque o cliente que deseja excluir.
2. Clique em Excluir.
3. Confirme a operação.
4. Consulte a tabela e verifique se o registro foi removido.

### Teste 5 — Limpar campos

1. Preencha alguns campos.
2. Clique em Limpar.
3. Confira se as informações foram apagadas.
4. Verifique se os botões retornaram ao estado inicial.

### Teste 6 — Acessar site

1. Informe um endereço válido no campo Site.
2. Clique em Acessar.
3. Confira se o navegador padrão foi aberto no endereço informado.

### Teste 7 — Gerar relatório PDF

1. Cadastre alguns clientes.
2. Clique no botão de relatório.
3. Verifique se o arquivo `clientes.pdf` foi criado.
4. Confira o título, a data, os dados dos clientes e o total apresentado.

---

## 23. Conclusão — Finalização do projeto BL-PDV

A implementação da janela de clientes representa a última etapa de desenvolvimento do projeto BL-PDV apresentada nesta sequência de aulas.

A estrutura utilizada segue o mesmo padrão do cadastro de fornecedores, reaproveitando os conhecimentos de Java Swing, Programação Orientada a Objetos, JDBC, SQL e geração de documentos PDF.

Com essa etapa, o sistema passa a contar com três áreas principais de gerenciamento:

- **Fornecedores:** cadastro e gerenciamento dos fornecedores.
- **Produtos:** cadastro e gerenciamento dos produtos e informações de estoque.
- **Clientes:** cadastro e gerenciamento dos clientes.

Também foram trabalhados conceitos importantes:

- Criação de tabelas e definição de campos no MySQL.
- Utilização de chave primária com `AUTO_INCREMENT`.
- Criação de classes Model, View e Controller.
- Encapsulamento com atributos privados, Getters e Setters.
- Eventos de botões com `ActionListener`.
- Validação de campos com `isBlank()`.
- Operações CRUD: Create, Read, Update e Delete.
- Consultas SQL com `SELECT`, `LIKE`, `INSERT`, `UPDATE` e `DELETE`.
- Conexão com o MySQL utilizando JDBC.
- Geração de relatórios em PDF com OpenPDF.
- Manipulação de arquivos e abertura automática de documentos.

### Guia rápido de memorização

| Operação | Comando SQL | Função |
|---|---|---|
| Adicionar | `INSERT` | Insere um novo cliente |
| Buscar | `SELECT` | Consulta os dados |
| Editar | `UPDATE` | Altera os dados |
| Excluir | `DELETE` | Remove um registro |
| Relatório | `SELECT` + OpenPDF | Consulta e gera o PDF |

**Próximo passo:** realizar os testes finais no Eclipse e no MySQL Workbench, corrigir os pontos identificados e confirmar o funcionamento completo da janela de clientes.

## Resumo Relâmpago — 10 linhas

1. A última etapa do BL-PDV consiste na criação da janela de cadastro de clientes.
2. A tabela `clientes` foi criada no MySQL com ID, nome, telefone, e-mail e site.
3. A classe `frmCliente` pertence ao pacote `view` e representa a interface gráfica.
4. A classe `Cliente` pertence ao pacote `model` e armazena os dados do cliente.
5. A classe `ClienteController` pertence ao pacote `controller` e realiza as operações com o banco.
6. O botão Adicionar utiliza `INSERT` para cadastrar novos clientes.
7. O botão Buscar utiliza `SELECT` e `LIKE` para localizar clientes pelo nome.
8. O botão Editar utiliza `UPDATE`, enquanto o botão Excluir utiliza `DELETE`.
9. O botão Limpar apaga os campos, e o botão Acessar abre o site informado no navegador.
10. O botão Relatório utiliza OpenPDF para gerar o arquivo `clientes.pdf`, finalizando as funcionalidades previstas para o projeto.
